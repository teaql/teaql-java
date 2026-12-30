#!/usr/bin/env bash
set -euo pipefail
repo="$(cd "$(dirname "$0")/../.." && pwd)"
mvn -B -ntp -f "$repo/pom.xml" -Pruntime-examples -pl examples/retail-stats-from -am \
    -Dtest=RetailStatsFromTest -Dsurefire.failIfNoSpecifiedTests=false "$@" test
