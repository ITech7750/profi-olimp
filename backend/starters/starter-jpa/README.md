# starter-jpa

Базовый reusable JPA starter для list/search endpoint-паттернов.

Содержит:

- `SpecificationSupport` с фильтрами по строкам, enum, `in`, date-range;
- `SpecificationComposer` (`allOf`/`anyOf`);
- `SortSupport` для безопасного парсинга сортировки;
- `ListSearchQuery` + `findByQuery` для типового list/search;
- repository utilities (`findByIdOrThrow`, `getRequired`, `deleteRequired` через exception supplier).
