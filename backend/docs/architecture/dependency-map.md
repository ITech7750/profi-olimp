# Карта зависимостей backend

Разрешенное направление зависимостей:

```text
services -> starters
services -> contracts
starters -> contracts
contracts -> generation и схемы
```

Запрещено:

- `contracts -> services`
- `starters -> services`
- предметная бизнес-логика внутри starter-модулей

## Основные зависимости

### `core-service`

- `starter-web`
- `starter-exception`
- `starter-logging`
- `starter-request-context`
- `starter-security`
- `starter-db`
- `starter-jpa`
- `starter-crud-jpa`
- `starter-validation`
- `starter-idempotency`
- `starter-locking`
- `starter-file-storage`
- `starter-seed-support`
- `starter-mapping`
- `starter-openapi`
- `starter-cqrs`
- `starter-kafka`
- `starter-cache`
- `starter-observability`
- `contract-core-api`

### `auth-service`

- `starter-web`
- `starter-exception`
- `starter-logging`
- `starter-request-context`
- `starter-security`
- `starter-auth-model`
- `starter-db`
- `starter-mapping`
- `starter-cache`
- `starter-openapi`
- `starter-observability`
- `contract-auth-api`
