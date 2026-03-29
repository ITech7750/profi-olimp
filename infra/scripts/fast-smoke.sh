#!/usr/bin/env bash
set -euo pipefail

CORE_HOST_URL="${CORE_HOST_URL:-http://localhost:8080}"
CORE_API_URL="${CORE_API_URL:-${CORE_HOST_URL}/api/core}"
AUTH_HOST_URL="${AUTH_HOST_URL:-http://localhost:8082}"
PG_HOST="${PG_HOST:-localhost}"
PG_PORT="${PG_PORT:-5432}"
PG_USER="${PG_USER:-admin}"
PG_DB="${PG_DB:-latit}"

fail() {
  echo "[FAIL] $1"
  exit 1
}

check_postgres() {
  if command -v pg_isready >/dev/null 2>&1; then
    pg_isready -h "${PG_HOST}" -p "${PG_PORT}" -U "${PG_USER}" -d "${PG_DB}" >/dev/null 2>&1 \
      || fail "PostgreSQL недоступен (${PG_HOST}:${PG_PORT}/${PG_DB})"
    echo "[OK] PostgreSQL доступен"
    return
  fi

  timeout 1 bash -c "cat < /dev/null > /dev/tcp/${PG_HOST}/${PG_PORT}" 2>/dev/null \
    || fail "PostgreSQL порт недоступен (${PG_HOST}:${PG_PORT})"
  echo "[OK] PostgreSQL порт доступен"
}

check_http_200() {
  local url="$1"
  local label="$2"
  local status
  status="$(curl -sS -o /tmp/fast-smoke-body.txt -w "%{http_code}" "${url}")" || fail "${label}: HTTP недоступен"
  [[ "${status}" == "200" ]] || fail "${label}: ожидался HTTP 200, получено ${status}"
  echo "[OK] ${label}"
}

echo "== Fast smoke: инфраструктура =="
check_postgres
check_http_200 "${CORE_HOST_URL}/actuator/health" "Actuator health"
if ! grep -q '"UP"' /tmp/fast-smoke-body.txt; then
  fail "Actuator health не содержит статус UP"
fi
check_http_200 "${CORE_HOST_URL}/v3/api-docs" "Swagger/OpenAPI"

echo
echo "== Fast smoke: авторизация =="

login_response_file="$(mktemp)"
login_status="$(curl -sS -o "${login_response_file}" -w "%{http_code}" \
  -H "Content-Type: application/json" \
  -X POST "${AUTH_HOST_URL}/auth/login" \
  --data '{"username":"admin","password":"admin"}')"

[[ "${login_status}" == "200" ]] || fail "Логин в auth-service вернул ${login_status}"
ACCESS_TOKEN="$(sed -n 's/.*"accessToken":"\([^"]*\)".*/\1/p' "${login_response_file}" | head -n1)"
rm -f "${login_response_file}"
[[ -n "${ACCESS_TOKEN}" ]] || fail "Не удалось извлечь access token из auth-service"
echo "[OK] Авторизация работает"

echo
echo "== Fast smoke: CRUD/CQRS сценарий =="

EVENT_ID="31111111-1111-1111-1111-111111111111"
SEAT_IDS=(
  "21111111-1111-1111-1111-111111111111"
  "21111111-1111-1111-1111-111111111112"
  "21111111-1111-1111-1111-111111111113"
  "21111111-1111-1111-1111-111111111114"
)

BOOKING_ID=""
USED_SEAT=""

for seat_id in "${SEAT_IDS[@]}"; do
  request_file="$(mktemp)"
  response_file="$(mktemp)"
  cat >"${request_file}" <<JSON
{
  "eventId": "${EVENT_ID}",
  "customerEmail": "smoke-$(date +%s)-${seat_id: -4}@example.com",
  "seatIds": ["${seat_id}"]
}
JSON

  status="$(curl -sS -o "${response_file}" -w "%{http_code}" \
    -H "Content-Type: application/json" \
    -H "Authorization: Bearer ${ACCESS_TOKEN}" \
    -X POST "${CORE_API_URL}/bookings" \
    --data @"${request_file}")"

  if [[ "${status}" == "200" ]]; then
    BOOKING_ID="$(sed -n 's/.*"bookingId":"\([^"]*\)".*/\1/p' "${response_file}" | head -n1)"
    USED_SEAT="${seat_id}"
    rm -f "${request_file}" "${response_file}"
    break
  fi

  rm -f "${request_file}" "${response_file}"
done

[[ -n "${BOOKING_ID}" ]] || fail "Не удалось выполнить базовый create booking (все demo-seat заняты)"
echo "[OK] Create booking: ${BOOKING_ID}"

summary_status="$(curl -sS -o /tmp/fast-smoke-summary.txt -w "%{http_code}" \
  -H "Authorization: Bearer ${ACCESS_TOKEN}" \
  "${CORE_API_URL}/bookings/read-models/${BOOKING_ID}")"
[[ "${summary_status}" == "200" ]] || fail "Read-model запрос вернул ${summary_status}"
echo "[OK] Read-model доступен"

conflict_file="$(mktemp)"
cat >"${conflict_file}" <<JSON
{
  "eventId": "${EVENT_ID}",
  "customerEmail": "smoke-conflict-$(date +%s)@example.com",
  "seatIds": ["${USED_SEAT}"]
}
JSON

conflict_status="$(curl -sS -o /tmp/fast-smoke-conflict.txt -w "%{http_code}" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer ${ACCESS_TOKEN}" \
  -X POST "${CORE_API_URL}/bookings" \
  --data @"${conflict_file}")"
rm -f "${conflict_file}"

[[ "${conflict_status}" == "409" ]] || fail "Ожидался 409 конфликт на повторное бронирование, получено ${conflict_status}"
echo "[OK] Бизнес-правило 409 работает"

echo
echo "Fast smoke пройден успешно."
