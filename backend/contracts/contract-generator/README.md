# Contract Generator

Этот модуль централизует OpenAPI-автогенерацию для всех `backend/contracts/*` как included Gradle build с convention plugin `olymp.contract-module`.

## Ответственность

- задавать единые generation tasks;
- держать build-logic отдельно от runnable сервисов;
- стандартизировать package naming и output layout;
- поддерживать contract-first сценарий и для backend, и для frontend.

## Основные задачи

- `generateServerInterfaces`
- `generateDtoModels`
- `generateApiClient`
- `generateTypeScriptClient`
- `syncGeneratedContracts`
- `syncFrontendClient`

## Куда идет результат

Временные артефакты:

- `build/generated/server`
- `build/generated/models`
- `build/generated/client`
- `build/generated/frontend-client`

Committed baseline:

- `src/generated/kotlin`
- `frontend/packages/generated-clients/src/autogen`

## Типовой сценарий

1. Изменить OpenAPI спецификацию.
2. Запустить generation tasks.
3. Синхронизировать backend и/или frontend артефакты.
4. Реализовать handwritten код поверх generated contracts.
