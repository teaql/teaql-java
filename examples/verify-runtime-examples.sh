#!/usr/bin/env bash
set -euo pipefail

repo_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
run_dir="$(mktemp -d)"
active_pid=""

cleanup() {
  local result=$?
  trap - EXIT
  if [[ -n "$active_pid" ]] && kill -0 "$active_pid" 2>/dev/null; then
    kill "$active_pid" 2>/dev/null || true
    wait "$active_pid" 2>/dev/null || true
  fi
  rm -rf "$run_dir"
  exit "$result"
}
trap cleanup EXIT

mvn -q -f "$repo_dir/pom.xml" \
  -Pruntime-examples \
  -pl examples/conformance/java-app-console,examples/school-management/java-app-console \
  -am package -DskipTests

run_example() {
  local name="$1"
  local jar="$2"
  local marker="$3"
  local repetition="$4"
  local log="$run_dir/$name-run-$repetition.log"
  local database="$run_dir/$name.db"

  java -jar "$jar" \
    "--spring.datasource.url=jdbc:sqlite:$database" \
    --server.port=0 >"$log" 2>&1 &
  active_pid=$!

  for _ in $(seq 1 240); do
    if grep -Fq "$marker" "$log"; then
      kill "$active_pid" 2>/dev/null || true
      wait "$active_pid" 2>/dev/null || true
      active_pid=""
      if [[ "$name" == "school-management" ]] && ! grep -Fq \
        'PASS Java request-owned comment/purpose gates and generated relation inheritance' "$log"; then
        printf 'FAIL school-management omitted request-intent verification\n' >&2
        sed -n '1,240p' "$log" >&2
        return 1
      fi
      if [[ "$name" == "school-management" ]]; then
        local bootstrap_marker='PASS Java generated bootstrap request intent, committed trace and reconciliation'
        local bootstrap_state='fresh=true originalVersion=1'
        if [[ "$repetition" == 2 ]]; then bootstrap_state='fresh=false originalVersion=3'; fi
        if ! grep -Fq "$bootstrap_marker $bootstrap_state" "$log"; then
          printf 'FAIL school-management omitted fresh/warm bootstrap trace verification\n' >&2
          sed -n '1,240p' "$log" >&2
          return 1
        fi
        printf '%s %s\n' "$bootstrap_marker" "$bootstrap_state"
      fi
      printf 'PASS %s run %s (same database)\n' "$name" "$repetition"
      return 0
    fi
    if ! kill -0 "$active_pid" 2>/dev/null; then
      wait "$active_pid" || true
      active_pid=""
      printf 'FAIL %s exited before its acceptance marker\n' "$name" >&2
      sed -n '1,240p' "$log" >&2
      return 1
    fi
    sleep 0.25
  done

  printf 'FAIL %s did not emit its acceptance marker within 60 seconds\n' "$name" >&2
  sed -n '1,240p' "$log" >&2
  return 1
}

for repetition in 1 2; do
  run_example \
    "conformance" \
    "$repo_dir/examples/conformance/java-app-console/target/deploy/runtime-example-conformance-service-0.0.1-SNAPSHOT.jar" \
    "PASS Java minimum runtime conformance: 8/8" "$repetition"

  run_example \
    "school-management" \
    "$repo_dir/examples/school-management/java-app-console/target/deploy/school-management-service-0.0.1-SNAPSHOT.jar" \
    "PASS Java School bootstrap, portable Query, and native SQLite Facet parity" "$repetition"
done

bash "$repo_dir/examples/retail-stats-from/verify.sh"
bash "$repo_dir/examples/trace-chain/verify.sh"
bash "$repo_dir/examples/committed-events/verify.sh"
bash "$repo_dir/examples/secret-provider/verify.sh"
if [[ -n "${TEAQL_CODEGEN_DIR:-}" ]]; then
  bash "$repo_dir/examples/shared-load-state/verify.sh" --generate
  bash "$repo_dir/examples/exact-decimal/verify.sh"
  printf 'PASS Java runtime examples: 8/8 (including retail statistics and generated exact Decimal)\n'
else
  bash "$repo_dir/examples/shared-load-state/verify.sh"
  printf 'PASS Java runtime examples: 7/7 (including retail statistics), generated exact Decimal requires TEAQL_CODEGEN_DIR\n'
fi
