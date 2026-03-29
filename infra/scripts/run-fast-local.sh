#!/usr/bin/env bash
set -euo pipefail

echo "Локальный fast-сценарий:"
echo "1. Проверка окружения: infra/scripts/preflight-check.sh"
echo "2. Поднимите PostgreSQL локально или через 'docker compose up postgres'."
echo "3. Запустите backend: ./gradlew :backend:services:core-service:bootRun"
echo "4. При необходимости запустите admin-app: cd frontend && npm install && npm run dev:admin"
echo "5. Прогон smoke: infra/scripts/fast-smoke.sh"
