#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"

COMPOSE_FILE="${COMPOSE_FILE:-docker-compose.yml}"

if ! command -v docker >/dev/null 2>&1; then
  echo "Docker не найден"
  exit 1
fi

echo "Сброс fast-окружения через ${COMPOSE_FILE}..."
docker compose -f "${COMPOSE_FILE}" down --volumes --remove-orphans
docker compose -f "${COMPOSE_FILE}" up -d postgres

echo "Готово: база и окружение сброшены, postgres поднят."
