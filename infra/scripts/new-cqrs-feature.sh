#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
source "${SCRIPT_DIR}/scaffold-common.sh"

if [[ $# -ne 1 ]]; then
  echo "Usage: $0 <feature-name>"
  exit 1
fi

RAW_NAME="$1"
FEATURE_CLASS="$(feature_var class "${RAW_NAME}")"
FEATURE_PACKAGE="$(feature_var package "${RAW_NAME}")"

CORE_MAIN_DIR="${ROOT_DIR}/backend/services/core-service/src/main/kotlin/com/olymp/platform/core/${FEATURE_PACKAGE}"
CORE_TEST_DIR="${ROOT_DIR}/backend/services/core-service/src/test/kotlin/com/olymp/platform/core/${FEATURE_PACKAGE}"
CORE_HTTP_DIR="${ROOT_DIR}/backend/services/core-service/src/test/resources/http"
CQRS_PACK="${ROOT_DIR}/backend/templates/api-cqrs-service"
TEST_PACK="${ROOT_DIR}/backend/templates/test-pack"
HTTP_PACK="${ROOT_DIR}/backend/templates/http-client-pack"

"${SCRIPT_DIR}/new-feature.sh" "${RAW_NAME}" >/dev/null

declare -A FILE_MAP=(
  ["command-template.kt.tpl"]="application/command/Create${FEATURE_CLASS}Command.kt"
  ["command-service-template.kt.tpl"]="application/command/${FEATURE_CLASS}CommandService.kt"
  ["command-handler-template.kt.tpl"]="application/command/Create${FEATURE_CLASS}CommandHandler.kt"
  ["query-template.kt.tpl"]="application/query/Get${FEATURE_CLASS}ReadModelQuery.kt"
  ["query-handler-template.kt.tpl"]="application/query/Get${FEATURE_CLASS}ReadModelQueryHandler.kt"
  ["projection-updater-template.kt.tpl"]="infrastructure/messaging/${FEATURE_CLASS}ProjectionUpdater.kt"
)

for template_name in "${!FILE_MAP[@]}"; do
  render_template \
    "${CQRS_PACK}/${template_name}" \
    "${CORE_MAIN_DIR}/${FILE_MAP[$template_name]}" \
    "${RAW_NAME}"
done

render_template \
  "${TEST_PACK}/cqrs-projection-test-template.kt" \
  "${CORE_TEST_DIR}/${FEATURE_CLASS}ProjectionIntegrationTest.kt" \
  "${RAW_NAME}"

render_template \
  "${HTTP_PACK}/cqrs-read-model.http" \
  "${CORE_HTTP_DIR}/${FEATURE_PACKAGE}-cqrs.http" \
  "${RAW_NAME}"

"${SCRIPT_DIR}/new-migration.sh" "${RAW_NAME}-read-model" read-model >/dev/null

echo "CQRS feature scaffold создан:"
echo "- Kotlin: ${CORE_MAIN_DIR}"
echo "- Projection test: ${CORE_TEST_DIR}/${FEATURE_CLASS}ProjectionIntegrationTest.kt"
echo "- Read-model migration добавлена"
