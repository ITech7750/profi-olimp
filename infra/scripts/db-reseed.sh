#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"

COMPOSE_FILE="${COMPOSE_FILE:-docker-compose.yml}"

if [[ -f ".env" ]]; then
  # shellcheck disable=SC1091
  source .env
fi

POSTGRES_DB="${POSTGRES_DB:-latit}"
POSTGRES_USER="${POSTGRES_USER:-admin}"

SEED_LOOKUP_FILE="${ROOT_DIR}/backend/services/core-service/src/main/resources/db/migration/V2__seed_lookup.sql"
SEED_DEMO_FILE="${ROOT_DIR}/backend/services/core-service/src/main/resources/db/migration/V3__seed_demo_domain.sql"

if ! docker compose -f "${COMPOSE_FILE}" ps postgres >/dev/null 2>&1; then
  echo "Сервис postgres не найден в ${COMPOSE_FILE}"
  exit 1
fi

if [[ "$(docker compose -f "${COMPOSE_FILE}" ps -q postgres)" == "" ]]; then
  docker compose -f "${COMPOSE_FILE}" up -d postgres
fi

echo "Очистка demo-данных..."
docker compose -f "${COMPOSE_FILE}" exec -T postgres psql -U "${POSTGRES_USER}" -d "${POSTGRES_DB}" <<'SQL'
delete from booking_summary_rm;
delete from booking_seat;
delete from booking;
delete from event;
delete from seat;
delete from venue;
delete from booking_status_lookup;
SQL

echo "Загрузка reference/demo seed..."
cat "${SEED_LOOKUP_FILE}" | docker compose -f "${COMPOSE_FILE}" exec -T postgres psql -U "${POSTGRES_USER}" -d "${POSTGRES_DB}" >/dev/null
cat "${SEED_DEMO_FILE}" | docker compose -f "${COMPOSE_FILE}" exec -T postgres psql -U "${POSTGRES_USER}" -d "${POSTGRES_DB}" >/dev/null

echo "Готово: seed-данные загружены повторно."
