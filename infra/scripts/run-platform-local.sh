#!/usr/bin/env bash
set -euo pipefail

echo "Локальный platform-сценарий:"
echo "1. Проверка окружения: infra/scripts/preflight-check.sh"
echo "2. Поднимите PostgreSQL локально или через Docker."
echo "3. Запустите auth-service: ./gradlew :backend:services:auth-service:bootRun"
echo "4. Запустите core-service: ./gradlew :backend:services:core-service:bootRun"
echo "5. Запустите gateway-service: ./gradlew :backend:services:gateway-service:bootRun"
echo "6. Для UI: cd frontend && npm install && npm run dev:admin"
