#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
OUTPUT_ROOT="${ROOT_DIR}/build/submission"
PACKAGE_NAME="olymp-platform-kit-submission"
STAGE_DIR="${OUTPUT_ROOT}/${PACKAGE_NAME}"
TIMESTAMP="$(date +%Y%m%d-%H%M%S)"
ARCHIVE_PATH="${OUTPUT_ROOT}/${PACKAGE_NAME}-${TIMESTAMP}.tar.gz"

copy_path() {
    local relative_path="$1"
    local source_path="${ROOT_DIR}/${relative_path}"
    local target_path="${STAGE_DIR}/${relative_path}"

    if [[ ! -e "${source_path}" ]]; then
        echo "Пропуск отсутствующего пути: ${relative_path}"
        return
    fi

    mkdir -p "$(dirname "${target_path}")"
    cp -a "${source_path}" "${target_path}"
}

rm -rf "${OUTPUT_ROOT}"
mkdir -p "${STAGE_DIR}"

INCLUDE_PATHS=(
    "README.md"
    ".env.example"
    ".gitignore"
    ".dockerignore"
    "build.gradle.kts"
    "settings.gradle.kts"
    "gradle.properties"
    "gradlew"
    "gradlew.bat"
    "gradle"
    "docker-compose.yml"
    "docker-compose.platform.yml"
    "docker-compose.showcase.yml"
    "backend/services"
    "backend/starters"
    "backend/contracts/contract-generator"
    "backend/contracts/contract-common"
    "backend/contracts/contract-auth-api"
    "backend/contracts/contract-core-api"
    "backend/contracts/contract-admin-api"
    "frontend/package.json"
    "frontend/package-lock.json"
    "frontend/tsconfig.base.json"
    "frontend/apps"
    "frontend/packages"
    "infra/docker"
    "infra/nginx"
    "infra/config-repo"
    "infra/scripts/preflight-check.sh"
    "infra/scripts/db-reset.sh"
    "infra/scripts/db-reseed.sh"
    "infra/scripts/fast-smoke.sh"
    "infra/scripts/run-fast-local.sh"
    "infra/scripts/run-platform-local.sh"
    "infra/scripts/generate-backend-contracts.sh"
    "infra/scripts/generate-frontend-clients.sh"
    "infra/scripts/package-submission.sh"
    "docs/submission"
)

for path in "${INCLUDE_PATHS[@]}"; do
    copy_path "${path}"
done

# Финальная зачистка на случай локальных артефактов внутри включенных путей.
find "${STAGE_DIR}" -type d \( -name build -o -name dist -o -name node_modules -o -name .gradle -o -name .kotlin -o -name .idea -o -name out \) -prune -exec rm -rf {} +
find "${STAGE_DIR}" -type f \( -name "*.iml" -o -name "*.log" -o -name ".DS_Store" \) -delete
find "${STAGE_DIR}" -type d -name ".lectorium-task-client" -prune -exec rm -rf {} +

tar -czf "${ARCHIVE_PATH}" -C "${OUTPUT_ROOT}" "${PACKAGE_NAME}"

echo "Submission-архив собран:"
echo "${ARCHIVE_PATH}"
