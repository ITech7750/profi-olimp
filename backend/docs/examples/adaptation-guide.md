# Быстрая адаптация под новую задачу

1. Проверить окружение: `infra/scripts/preflight-check.sh`.
2. Создать каркас:
   - CRUD: `infra/scripts/new-crud-feature.sh <name>`
   - CQRS: `infra/scripts/new-cqrs-feature.sh <name>`
3. Создать/доработать миграции: `infra/scripts/new-migration.sh <name>`.
4. Создать OpenAPI fragment: `infra/scripts/new-openapi-fragment.sh <name>`.
5. Перегенерировать контракты/клиенты:
   - `infra/scripts/generate-backend-contracts.sh`
   - `infra/scripts/generate-frontend-clients.sh`
6. Прогнать smoke: `infra/scripts/fast-smoke.sh`.
