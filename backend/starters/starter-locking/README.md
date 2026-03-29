# starter-locking

Starter для олимпиадных задач с конкурентным доступом (booking/order/reservation).

Содержит:

- `OptimisticLockingSupport` для унификации обработки optimistic lock ошибок в `409 Conflict`;
- `LockingPort` + `InMemoryLockingPort` для простого key-based локинга на уровне приложения;
- `RowLevelLockingPatterns` с базовыми SQL-паттернами (`FOR UPDATE`, `SKIP LOCKED`).

Практический сценарий: защищать create/confirm операции в высококонкурентных участках без тяжелой инфраструктуры.
