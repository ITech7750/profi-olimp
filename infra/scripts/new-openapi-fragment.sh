#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
source "${SCRIPT_DIR}/scaffold-common.sh"

if [[ $# -ne 1 ]]; then
  echo "Usage: $0 <feature-name>"
  exit 1
fi

RAW_NAME="$1"
SLUG="$(feature_var slug "${RAW_NAME}")"

FRAGMENTS_DIR="${ROOT_DIR}/backend/contracts/contract-core-api/src/main/resources/openapi/fragments"
CORE_API_FILE="${ROOT_DIR}/backend/contracts/contract-core-api/src/main/resources/openapi/core-api.yaml"
TEMPLATE_FILE="${ROOT_DIR}/backend/templates/openapi-pack/feature-fragment-template.yaml"
TARGET_FILE="${FRAGMENTS_DIR}/${SLUG}.yaml"

mkdir -p "${FRAGMENTS_DIR}"
render_template "${TEMPLATE_FILE}" "${TARGET_FILE}" "${RAW_NAME}"

if [[ -f "${CORE_API_FILE}" ]]; then
  if ! grep -q "^x-feature-fragments:" "${CORE_API_FILE}"; then
    {
      echo
      echo "x-feature-fragments:"
    } >>"${CORE_API_FILE}"
  fi

  if ! grep -q "fragments/${SLUG}.yaml" "${CORE_API_FILE}"; then
    echo "  - fragments/${SLUG}.yaml" >>"${CORE_API_FILE}"
  fi
fi

echo "OpenAPI fragment создан: ${TARGET_FILE}"
