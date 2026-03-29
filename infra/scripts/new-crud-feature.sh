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
CRUD_PACK="${ROOT_DIR}/backend/templates/jpa-crud-pack"
TEST_PACK="${ROOT_DIR}/backend/templates/test-pack"

declare -A FILE_MAP=(
  ["entity-template.kt"]="domain/entity/${FEATURE_CLASS}Entity.kt"
  ["repository-template.kt"]="infrastructure/repository/${FEATURE_CLASS}JpaRepository.kt"
  ["request-create-template.kt"]="dto/request/${FEATURE_CLASS}CreateRequest.kt"
  ["request-update-template.kt"]="dto/request/${FEATURE_CLASS}UpdateRequest.kt"
  ["response-template.kt"]="dto/response/${FEATURE_CLASS}Response.kt"
  ["mapper-template.kt"]="application/mapper/${FEATURE_CLASS}Mapper.kt"
  ["service-template.kt"]="application/service/${FEATURE_CLASS}Service.kt"
  ["controller-template.kt"]="controller/${FEATURE_CLASS}Controller.kt"
)

for template_name in "${!FILE_MAP[@]}"; do
  render_template \
    "${CRUD_PACK}/${template_name}" \
    "${CORE_MAIN_DIR}/${FILE_MAP[$template_name]}" \
    "${RAW_NAME}"
done

render_template \
  "${CRUD_PACK}/http-examples.http" \
  "${CORE_HTTP_DIR}/${FEATURE_PACKAGE}-crud.http" \
  "${RAW_NAME}"

render_template \
  "${TEST_PACK}/controller-integration-test-template.kt" \
  "${CORE_TEST_DIR}/${FEATURE_CLASS}ControllerIntegrationTest.kt" \
  "${RAW_NAME}"

render_template \
  "${TEST_PACK}/conflict-409-test-template.kt" \
  "${CORE_TEST_DIR}/${FEATURE_CLASS}ConflictIntegrationTest.kt" \
  "${RAW_NAME}"

"${SCRIPT_DIR}/new-migration.sh" "${RAW_NAME}" >/dev/null
"${SCRIPT_DIR}/new-openapi-fragment.sh" "${RAW_NAME}" >/dev/null

echo "CRUD feature scaffold создан:"
echo "- Kotlin: ${CORE_MAIN_DIR}"
echo "- Tests: ${CORE_TEST_DIR}"
echo "- HTTP: ${CORE_HTTP_DIR}/${FEATURE_PACKAGE}-crud.http"
