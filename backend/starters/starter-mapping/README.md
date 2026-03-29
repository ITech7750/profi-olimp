# starter-mapping

Reusable mapping-слой на базе MapStruct для backend сервисов.

В модуле:

- `PlatformMapperConfig` с едиными правилами компиляции и null-handling;
- `CommonTypeConverters` для `UUID`, `Instant`, `OffsetDateTime`;
- `EnumMappingSupport` для enum/string сценариев;
- mapping patterns (`CreateRequestMapper`, `UpdateRequestMapper`, `EntityResponseMapper`, `ReadModelMapper`).

Когда использовать auto mapping (MapStruct):

- простые DTO/entity преобразования;
- update-паттерны с `@MappingTarget`;
- стабильные, однотипные CRUD маппинги.

Когда лучше ручной mapping:

- сложные aggregate-графы и nested коллекции с правилами порядка;
- CQRS read-model сборка из нескольких источников;
- обогащение ответа данными из внешних сервисов/кэша.
