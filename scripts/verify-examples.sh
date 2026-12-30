#!/usr/bin/env bash
set -euo pipefail

mode="${1:-}"
if [[ "$#" -gt 1 || ( "$mode" != "" && "$mode" != "--after-shared-load-state" ) ]]; then
  echo "Usage: bash scripts/verify-examples.sh [--after-shared-load-state]" >&2
  exit 2
fi

repo="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
evidence_dir="${TEAQL_EXAMPLES_EVIDENCE_DIR:-$(mktemp -d -t teaql-java-examples-evidence.XXXXXXXX)}"
verification_dir="$evidence_dir/runtime"
mkdir -p "$verification_dir"
build_dir="$(mktemp -d -t teaql-java-examples-build.XXXXXXXX)"
cleanup() { result=$?; trap - EXIT; wait; rm -rf -- "$build_dir"; exit "$result"; }
trap cleanup EXIT
: "${TEAQL_CODEGEN_DIR:?Set TEAQL_CODEGEN_DIR to the local generator checkout}"
node "$repo/scripts/prepare-example-isolation.cjs" "$build_dir" "$TEAQL_CODEGEN_DIR" "$evidence_dir"
runtime_version="$(node -e 'const fs=require("fs");process.stdout.write(fs.readFileSync(process.argv[1],"utf8").match(/<version>([^<]+)<\/version>/)[1])' "$repo/pom.xml")"
export MAVEN_OPTS="${MAVEN_OPTS:-} -Dmaven.repo.local=$build_dir/maven"
# Use an explicit Maven user property so the binding also works with older Maven launchers.
export TEAQL_EXAMPLE_MAVEN="$(command -v mvn)"
export TEAQL_EXAMPLE_RUNTIME_VERSION="$runtime_version"
mkdir "$build_dir/bin"
cat > "$build_dir/bin/mvn" <<'MAVEN'
#!/usr/bin/env bash
exec "$TEAQL_EXAMPLE_MAVEN" "-Dteaql.version=$TEAQL_EXAMPLE_RUNTIME_VERSION" "$@"
MAVEN
chmod +x "$build_dir/bin/mvn"
export PATH="$build_dir/bin:$PATH"
export TEAQL_MAVEN_DEPENDENCY_CACHE="$build_dir/maven"
echo "Native example artifacts use an isolated disposable Maven repository; compact evidence: $evidence_dir"
expected=(business-id-runtime committed-events conformance exact-decimal fix-e-alignment http-resilience inheritance-save object-storage order-line-editor order-management retail-stats-from round-trip-reference-runtime scalar-type-probe school-management secret-provider security-foundations shared-load-state standard-order supplier-onboarding-i18n trace-chain)
mapfile -t actual < <(find "$repo/examples" -mindepth 1 -maxdepth 1 -type d -printf '%f\n' | sort)
if [[ "${actual[*]}" != "${expected[*]}" ]]; then
  echo "example inventory changed; update scripts/verify-examples.sh: ${actual[*]}" >&2
  exit 1
fi

cd "$repo"
if [[ -z "$mode" ]]; then
# This verifier needs original Git provenance and already creates its own
# disposable source-paired reactor. It never builds in the source repository.
node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/fix-e-alignment/verify-local.cjs"
node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/inheritance-save/verify.cjs" \
  --output "$evidence_dir/inheritance-save"
bash examples/object-storage/verify.sh
bash examples/http-resilience/verify.sh
TEAQL_SUPPLIER_SYNC_EVIDENCE_DIR="$evidence_dir/supplier-order-sync" bash examples/http-resilience/verify-sync.sh
bash examples/committed-events/verify.sh
bash examples/secret-provider/verify.sh
mvn -q -DskipTests install
mvn -q -pl teaql-sqlite \
  -Dtest=DerivedQueryTraceSqliteTest,LikeIntentPrivacySqliteTest,TypedIntentPrivacySqliteTest test
mvn -q -pl examples/business-id-runtime \
  -Dtest=BusinessIdRuntimeExampleTest test
mvn -q -o -f examples/business-id-runtime/java-lib-core/lib/pom.xml -DskipTests install
TEAQL_BUSINESS_ID_KEY_V1_HEX=000102030405060708090a0b0c0d0e0f101112131415161718191a1b1c1d1e1f \
TEAQL_PURCHASE_NUMBERING_ROUND=inventory \
mvn -q -o -f examples/business-id-runtime/java-app-console/pom.xml compile \
  org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=com.teaql.purchaseordernumbering.App \
  "-Dexec.args=--teaql.datasource.url=jdbc:sqlite:$evidence_dir/business-id.sqlite"
mvn -q -pl examples/security-foundations \
  -Dtest=SecurityFoundationsExampleTest,SqlRelationMaskingTest test
TEAQL_ORDER_PRIVACY_EVIDENCE_DIR="$evidence_dir/order-privacy" bash examples/security-foundations/verify-privacy.sh
TEAQL_REFERENCE_EVIDENCE_DIR="$evidence_dir/round-trip-reference" bash examples/round-trip-reference-runtime/verify.sh
TEAQL_CONFORMANCE_EVIDENCE_DIR="$evidence_dir/conformance" bash examples/conformance/verify.sh
mvn -q -f examples/school-management/java-lib-core/lib/pom.xml install -DskipTests
mvn -q -f examples/school-management/java-app-console/pom.xml spring-boot:run \
  -Dspring-boot.run.arguments="--spring.main.web-application-type=none --spring.datasource.url=jdbc:sqlite:$verification_dir/school-management.db"
TEAQL_ORDER_EVIDENCE_DIR="$evidence_dir/order-management" bash examples/order-management/verify.sh
bash examples/trace-chain/verify.sh
bash examples/trace-chain/verify-standard-telemetry.sh
TEAQL_JAVA_STANDARD_ORDER_EVIDENCE_DIR="$verification_dir/standard-order" bash examples/standard-order/verify.sh
TEAQL_CODEGEN_DIR="$build_dir/generator" bash examples/shared-load-state/verify.sh --generate
TEAQL_LOAD_STATE_EVIDENCE_DIR="$evidence_dir/shared-load-state" bash examples/shared-load-state/verify.sh --workspace
TEAQL_MAINSTREAM_EVIDENCE_DIR="$evidence_dir/mainstream-reference" bash examples/shared-load-state/benchmark-mainstream.sh --workspace
else
  mvn -q -DskipTests install
fi
bash examples/retail-stats-from/verify.sh -o
TEAQL_JAVA_EXACT_EVIDENCE_DIR="$evidence_dir/exact-decimal" \
  bash "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/exact-decimal/verify.sh"
TEAQL_FREIGHT_QUOTE_EVIDENCE_DIR="$evidence_dir/freight-quotes" bash "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-freight-quotes.sh"
TEAQL_JAVA_SCALAR_EVIDENCE_DIR="$evidence_dir/scalar-type-probe" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-local.cjs"
TEAQL_JAVA_SCALAR_EVIDENCE_DIR="$evidence_dir/scalar-finite" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-local.cjs" --finite
TEAQL_JAVA_SCALAR_EVIDENCE_DIR="$evidence_dir/restoration-views" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-local.cjs" --restoration-views
TEAQL_JAVA_SCALAR_EVIDENCE_DIR="$evidence_dir/outer-replay" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-local.cjs" --outer-replay
TEAQL_JAVA_SCALAR_EVIDENCE_DIR="$evidence_dir/jdbc-exact" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-local.cjs" --jdbc-exact
TEAQL_JAVA_SCALAR_EVIDENCE_DIR="$evidence_dir/sql-millisecond" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-local.cjs" --sql-millis
TEAQL_JAVA_SCALAR_EVIDENCE_DIR="$evidence_dir/empty-aggregates" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-local.cjs" --empty
TEAQL_JAVA_SCALAR_EVIDENCE_DIR="$evidence_dir/memory-empty-aggregates" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-local.cjs" --memory-empty
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/json-profiles" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs"
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/json-lifecycle" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs" --lifecycle
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/json-numeric" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs" --numeric
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/json-temporal" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs" --temporal
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/json-local-datetime" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs" --local-datetime
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/rejected-mutation" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs" --rejected
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/explicit-null" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs" --explicit-null
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/loaded-revert" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs" --loaded-revert
TEAQL_JAVA_JSON_PROFILE_EVIDENCE_DIR="$evidence_dir/version-lifecycle" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/scalar-type-probe/verify-json-profiles.cjs" --version-lifecycle
node "$repo/examples/conformance/context-derived/verify-local.cjs"
TEAQL_NATURAL_MESSAGES_EVIDENCE_DIR="$evidence_dir/natural-messages" \
  node "${TEAQL_JAVA_EXAMPLE_SOURCE_ROOT:-$repo}/examples/conformance/natural-messages/verify-local.cjs"
bash examples/order-line-editor/run.sh
bash "$repo/examples/supplier-onboarding-i18n/run.sh" --verify > "$evidence_dir/supplier-i18n.jsonl"
if [[ -z "$mode" ]]; then
  echo "PASS: all Java examples"
else
  echo "PASS: Java examples after shared load state"
fi
