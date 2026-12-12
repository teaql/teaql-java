#!/bin/sh
set -eu
cd "$(dirname "$0")/../.."
if [ "$#" -gt 1 ]; then
    echo 'Usage: run.sh [positive quantity]' >&2
    exit 2
fi
if [ -z "${TEAQL_SECURE_DOC_REF_KEY+x}" ]; then
    TEAQL_SECURE_DOC_REF_KEY=$(openssl rand -base64 32)
    export TEAQL_SECURE_DOC_REF_KEY
fi
exec mvn -q -pl examples/order-line-editor -am -Prun-order-line-editor "-Dorder.quantity=${1-5}" compile
