# Runbook: Scaffolding

## Новый CRUD кейс

```bash
infra/scripts/new-crud-feature.sh product
infra/scripts/new-migration.sh product
infra/scripts/new-openapi-fragment.sh product
infra/scripts/generate-backend-contracts.sh
infra/scripts/generate-frontend-clients.sh
```

Шаблоны:

- `backend/templates/jpa-crud-pack`
- `backend/templates/migration-pack`
- `backend/templates/http-client-pack`
- `backend/templates/test-pack`

## Новый CQRS кейс

```bash
infra/scripts/new-cqrs-feature.sh booking-projection
infra/scripts/new-migration.sh booking-projection read-model
infra/scripts/new-openapi-fragment.sh booking-projection
infra/scripts/generate-backend-contracts.sh
infra/scripts/generate-frontend-clients.sh
```

Шаблоны:

- `backend/templates/feature-pack`
- `backend/templates/api-cqrs-service`
- `backend/templates/migration-pack`
- `backend/templates/test-pack`

## Проверка и reset

```bash
infra/scripts/preflight-check.sh
infra/scripts/fast-smoke.sh
infra/scripts/db-reset.sh
infra/scripts/db-reseed.sh
```

Учебные сценарии с готовыми README: `backend/examples/*`.
