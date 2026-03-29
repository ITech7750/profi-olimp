#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"

EXIT_CODE=0

check_command() {
  local command_name="$1"
  local label="$2"
  if command -v "${command_name}" >/dev/null 2>&1; then
    echo "[OK] ${label}: $(command -v "${command_name}")"
  else
    echo "[FAIL] ${label}: не найден (${command_name})"
    EXIT_CODE=1
  fi
}

check_port_free() {
  local port="$1"

  if command -v ss >/dev/null 2>&1; then
    if ss -ltn | awk '{print $4}' | grep -Eq "(^|:)${port}$"; then
      echo "[FAIL] Порт ${port} занят"
      EXIT_CODE=1
    else
      echo "[OK] Порт ${port} свободен"
    fi
    return
  fi

  if command -v lsof >/dev/null 2>&1; then
    if lsof -iTCP -sTCP:LISTEN -P | awk '{print $9}' | grep -Eq ":${port}$"; then
      echo "[FAIL] Порт ${port} занят"
      EXIT_CODE=1
    else
      echo "[OK] Порт ${port} свободен"
    fi
    return
  fi

  echo "[WARN] Не удалось проверить порт ${port}: нет ss/lsof"
}

echo "== Проверка инструментов =="
check_command java "Java"
check_command docker "Docker"
check_command node "Node.js"
check_command npm "NPM"

if [[ -x "./gradlew" ]]; then
  echo "[OK] Gradle wrapper: ./gradlew"
else
  echo "[FAIL] Gradle wrapper отсутствует или не исполняемый: ./gradlew"
  EXIT_CODE=1
fi

if command -v docker >/dev/null 2>&1; then
  if docker info >/dev/null 2>&1; then
    echo "[OK] Docker daemon доступен"
  else
    echo "[FAIL] Docker daemon недоступен"
    EXIT_CODE=1
  fi
fi

echo
echo "== Проверка портов =="
for port in 5432 8080 8081 8082 4173 4174 6379 8090 9092; do
  check_port_free "${port}"
done

echo
echo "== Проверка .env =="
if [[ ! -f ".env" ]]; then
  echo "[FAIL] Файл .env не найден (можно создать из .env.example)"
  EXIT_CODE=1
else
  echo "[OK] Файл .env найден"
  while IFS= read -r key; do
    [[ -z "${key}" ]] && continue
    if grep -q "^${key}=" .env; then
      echo "[OK] ${key}"
    else
      echo "[FAIL] В .env отсутствует ${key}"
      EXIT_CODE=1
    fi
  done < <(grep -E '^[A-Z0-9_]+=' .env.example | cut -d'=' -f1)
fi

echo
if [[ ${EXIT_CODE} -eq 0 ]]; then
  echo "Preflight завершен: локальное окружение готово."
else
  echo "Preflight завершен с ошибками."
fi

exit ${EXIT_CODE}
