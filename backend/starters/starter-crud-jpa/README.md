# starter-crud-jpa

Легковесный reusable starter для ускорения типовых CRUD/JPA-кейсов.

Содержит:

- `findByIdOrThrow`, `getRequired`, `existsOrConflict`, `deleteRequired`;
- `CrudServiceSupport` для простых create/get/list/update/delete сценариев;
- `CrudListQuery` и `toPageable` для paging/sorting/filter baseline;
- conventions по формулировке типовых `404/409` сообщений.

Назначение starter'а: убрать ручную рутину в простых олимпиадных кейсах, не превращая код в тяжелый generic framework.
