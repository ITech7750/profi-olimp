# starter-idempotency

Reusable starter для обработки `Idempotency-Key` в create-операциях.

Содержит:

- `IdempotencyStore` abstraction;
- `InMemoryIdempotencyStore`;
- `RedisIdempotencyStore` (включается `app.idempotency.redis.enabled=true`);
- `IdempotencySupport.execute(...)` для dedup/replay поведения;
- replay-правила и TTL через `app.idempotency.*`.

Базовый flow:

1. первый запрос с ключом выполняется и кеширует успешный ответ;
2. повтор с тем же payload возвращает replay того же ответа;
3. повтор с тем же ключом, но другим payload возвращает `409 Conflict`.
