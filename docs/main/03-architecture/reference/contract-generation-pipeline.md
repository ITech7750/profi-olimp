# Contract-first и генерация

## Источник истины

OpenAPI спецификация хранится в `backend/contracts`.

Пример layout:

```text
backend/contracts/contract-core-api/src/main/resources/openapi/
├── core-api.yaml
└── fragments/
    ├── TODO-feature-1.yaml
    ├── TODO-feature-2.yaml
    └── TODO-feature-n.yaml
```

## Пайплайн

1. Изменяется OpenAPI-спецификация.
2. Запускаются generation tasks.
3. Generated backend baseline синхронизируется в `src/generated/kotlin`.
4. Generated frontend baseline синхронизируется в `frontend/packages/generated-clients/src/autogen`.
5. Handwritten код реализуется поверх generated-контрактов.

## Почему это важно

- backend и frontend используют один transport-источник истины;
- DTO не нужно поддерживать вручную в двух местах;
- изменения API контролируются через контракт, а не через случайные расхождения кода.
