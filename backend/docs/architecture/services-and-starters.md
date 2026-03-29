# Сервисы, стартеры и контракты

## Сервисы

- `core-service` — основной API/DB сервис.
- `auth-service` — аутентификация и JWT.
- `gateway-service` — маршрутизация и контекст запроса.
- `config-server` — конфигурация для showcase-сценария.
- `discovery-service` — registry для showcase-сценария.

## Стартеры

Стартеры не являются runnable. Они задают платформенный reusable слой:

- web / exception / logging / request-context
- security / auth-model
- db / jpa / mapping
- crud-jpa / validation
- idempotency / locking
- file-storage / seed-support
- openapi / contract-client
- cqrs / kafka / cache
- observability / test

Усиленные starter'ы:

- `starter-jpa`: richer specification/filter/sort/list-search support;
- `starter-mapping`: единый MapStruct config + common converters + mapping patterns.

## Контракты

Контракты являются источником истины для backend и frontend:

- OpenAPI спецификации;
- transport-модели;
- generation-setup;
- committed generated baseline.
