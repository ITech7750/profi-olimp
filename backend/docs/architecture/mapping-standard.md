# Стандарт маппинга

Единый инструмент маппинга в backend — MapStruct.

Опорный модуль:

- `backend/starters/starter-mapping`
- `PlatformMapperConfig`
- `CommonTypeConverters` (`UUID`, `Instant`, `OffsetDateTime`)
- `EnumMappingSupport`
- CRUD/CQRS mapping patterns (`CreateRequestMapper`, `UpdateRequestMapper`, `ReadModelMapper`)

## Что маппится автоматически

- `Request -> Domain`
- `Domain -> Response`
- `Entity -> Domain`
- `Domain -> Entity`
- `internal model -> generated contract response`

## Когда ручной mapping допустим

- сложные aggregate-графы;
- проекции и read-model;
- вычисляемые поля и специальные правила преобразования.

## Практическое правило для олимпиады

- авто-маппинг использовать по умолчанию в простых CRUD кейсах;
- ручной mapping применять в CQRS проекциях, сложных join-сборках и нестандартной бизнес-логике.
