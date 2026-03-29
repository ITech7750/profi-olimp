# starter-validation

Reusable starter для унифицированной валидации request/DTO-моделей.

Содержит:

- `@DateRange` и `DateRangeValidator` для cross-field проверки диапазонов;
- `@AllowedValues` для enum/string whitelist;
- `@NullOrNotBlank` для опциональных строковых полей;
- `ValidationExceptionSupport` для ручной domain/application валидации через общий `ValidationException`.

Starter интегрируется с уже существующим `GlobalExceptionHandler` через стандартные ошибки валидации и `ValidationException`.
