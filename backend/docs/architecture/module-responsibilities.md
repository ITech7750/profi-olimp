# Ответственность модулей backend

## `backend/services`

Содержат:

- runtime-конфигурацию;
- контроллеры;
- application/domain/infrastructure код;
- service-specific wiring.

## `backend/starters`

Содержат:

- auto-config;
- utility и support code;
- общие стандарты web/security/logging/db/mapping/test.

## `backend/contracts`

Содержат:

- OpenAPI;
- transport schemas;
- generation setup;
- generated baseline.

## `backend/templates`

Содержат scaffold-ready pack'и:

- CRUD/JPA template pack;
- migration/template packs;
- feature/http/test packs;
- OpenAPI and submission templates.
