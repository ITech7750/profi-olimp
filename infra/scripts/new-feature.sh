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

TEMPLATE_ROOT="${ROOT_DIR}/backend/templates/feature-pack"
CORE_MAIN_DIR="${ROOT_DIR}/backend/services/core-service/src/main/kotlin/com/olymp/platform/core/${FEATURE_PACKAGE}"
CORE_TEST_DIR="${ROOT_DIR}/backend/services/core-service/src/test/kotlin/com/olymp/platform/core/${FEATURE_PACKAGE}"

if [[ ! -d "${TEMPLATE_ROOT}/kotlin" ]]; then
  echo "Template pack not found: ${TEMPLATE_ROOT}/kotlin"
  exit 1
fi

while IFS= read -r template; do
  rel="${template#${TEMPLATE_ROOT}/kotlin/}"
  rel_no_tpl="${rel%.tpl}"
  dir_part="$(dirname "${rel_no_tpl}")"
  file_part="$(basename "${rel_no_tpl}")"
  file_part="${file_part//Feature/${FEATURE_CLASS}}"

  render_template "${template}" "${CORE_MAIN_DIR}/${dir_part}/${file_part}" "${RAW_NAME}"
done < <(find "${TEMPLATE_ROOT}/kotlin" -type f -name "*.tpl" | sort)

render_template \
  "${TEMPLATE_ROOT}/test/FeatureServiceTest.kt.tpl" \
  "${CORE_TEST_DIR}/${FEATURE_CLASS}ServiceTest.kt" \
  "${RAW_NAME}"

"${SCRIPT_DIR}/new-migration.sh" "${RAW_NAME}" >/dev/null
"${SCRIPT_DIR}/new-openapi-fragment.sh" "${RAW_NAME}" >/dev/null

echo "Feature scaffold создан:"
echo "- Kotlin: ${CORE_MAIN_DIR}"
echo "- Test: ${CORE_TEST_DIR}/${FEATURE_CLASS}ServiceTest.kt"
echo "- Migration и OpenAPI fragment созданы отдельными скриптами"
