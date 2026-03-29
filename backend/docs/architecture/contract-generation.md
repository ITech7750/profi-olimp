# Контракты и автогенерация

Источник истины для API находится в `backend/contracts`.

Контрактный пайплайн обслуживает два потребителя:

1. backend-сервисы получают generated interfaces/models;
2. frontend получает TypeScript артефакты в `frontend/packages/generated-clients`.

## Основные задачи

- `generateServerInterfaces`
- `generateDtoModels`
- `generateApiClient`
- `generateTypeScriptClient`
- `syncGeneratedContracts`
- `syncFrontendClient`

## Правило ручных изменений

Можно изменять вручную:

- OpenAPI спецификацию;
- handwritten код в сервисах;
- reusable starter-модули.

Нельзя считать handwritten code:

- артефакты в `build/generated/*`;
- committed generated baseline без обновления OpenAPI.

## Feature-based layout для OpenAPI

Рекомендуемая структура:

```text
backend/contracts/contract-core-api/src/main/resources/openapi/
├── core-api.yaml
└── fragments/
    ├── booking.yaml
    ├── event.yaml
    └── <new-feature>.yaml
```

Быстрое создание фрагмента:

```bash
infra/scripts/new-openapi-fragment.sh ticket
```

## Pipeline новой feature

1. `template`:
   - взять шаблоны из `backend/templates/openapi-pack` и `backend/templates/feature-pack`;
2. `openapi fragment`:
   - создать/доработать fragment в `openapi/fragments`;
3. `generation`:
   - `infra/scripts/generate-backend-contracts.sh`
   - `infra/scripts/generate-frontend-clients.sh`
4. `implementation`:
   - реализовать controller/service/repository в `core-service`;
5. `verification`:
   - `infra/scripts/fast-smoke.sh` и feature-specific тесты.
