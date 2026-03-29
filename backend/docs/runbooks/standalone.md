# Runbook: Fast mode

Состав:

- `postgres`
- `core-service`
- optional `admin-app`

Команды:

```bash
docker compose up --build
docker compose --profile ui up --build
```

## Типовая проблема Flyway

Ошибка:

`Found non-empty schema(s) "public" but no schema history table`

означает, что в БД уже есть таблицы, но нет `flyway_schema_history`.

Рекомендуемый путь:

1. `infra/scripts/db-reset.sh`
2. Повторный запуск `core-service`.

Альтернатива (если нужно сохранить текущие таблицы):

```bash
SPRING_FLYWAY_BASELINE_ON_MIGRATE=true ./gradlew :backend:services:core-service:bootRun
```
