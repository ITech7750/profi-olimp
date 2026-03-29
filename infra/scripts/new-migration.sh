#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
source "${SCRIPT_DIR}/scaffold-common.sh"

if [[ $# -lt 1 || $# -gt 2 ]]; then
  echo "Usage: $0 <name> [aggregate|child|m2m|history|read-model|seed]"
  exit 1
fi

RAW_NAME="$1"
TYPE="${2:-aggregate}"

MIGRATIONS_DIR="${ROOT_DIR}/backend/services/core-service/src/main/resources/db/migration"
PACK_DIR="${ROOT_DIR}/backend/templates/migration-pack"

case "${TYPE}" in
  aggregate) TEMPLATE_FILE="${PACK_DIR}/aggregate-root-template.sql" ;;
  child) TEMPLATE_FILE="${PACK_DIR}/child-table-template.sql" ;;
  m2m) TEMPLATE_FILE="${PACK_DIR}/many-to-many-template.sql" ;;
  history) TEMPLATE_FILE="${PACK_DIR}/audit-history-template.sql" ;;
  read-model) TEMPLATE_FILE="${PACK_DIR}/read-model-template.sql" ;;
  seed) TEMPLATE_FILE="${PACK_DIR}/seed-template.sql" ;;
  *)
    echo "Unknown migration type: ${TYPE}"
    exit 1
    ;;
esac

TARGET_FILE="$(next_migration_file "${MIGRATIONS_DIR}" "${RAW_NAME}")"
render_template "${TEMPLATE_FILE}" "${TARGET_FILE}" "${RAW_NAME}"

echo "Migration создана: ${TARGET_FILE}"
