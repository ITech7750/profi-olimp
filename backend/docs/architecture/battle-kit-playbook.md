# Battle Kit Playbook

Практический выбор блоков под олимпиадный кейс.

## Если задача в основном CRUD

Использовать в первую очередь:

- `starter-crud-jpa`
- `starter-validation`
- `starter-jpa`
- `backend/templates/jpa-crud-pack`
- `backend/templates/migration-pack`
- `backend/templates/http-client-pack`
- `backend/templates/test-pack`

Скрипты:

- `infra/scripts/new-crud-feature.sh <name>`
- `infra/scripts/new-migration.sh <name>`
- `infra/scripts/new-openapi-fragment.sh <name>`

## Если задача включает CQRS/read-model

Добавить к CRUD-набору:

- `starter-cqrs`
- `starter-locking` (для конкурентных потоков)
- `starter-idempotency` (для безопасных command create)
- `backend/templates/api-cqrs-service`
- `backend/templates/feature-pack`

Скрипты:

- `infra/scripts/new-cqrs-feature.sh <name>`
- `infra/scripts/new-migration.sh <name> read-model`
- `infra/scripts/new-openapi-fragment.sh <name>`

## Общий pipeline

1. `preflight-check.sh`
2. создать feature scaffold
3. создать migration
4. создать OpenAPI fragment
5. сгенерировать backend/frontend контракты
6. реализовать бизнес-логику
7. `fast-smoke.sh`
