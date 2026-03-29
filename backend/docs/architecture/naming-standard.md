# Стандарт именования Kotlin / Spring

Базовая схема слоев:

```text
Controller -> Application -> Domain <-> Infrastructure
```

## Пакеты

- `controller`
- `application/service`
- `application/mapper`
- `application/factory`
- `domain/entity`
- `domain/model`
- `domain/service`
- `domain/port`
- `infrastructure/client`
- `infrastructure/repository`
- `infrastructure/adapter`
- `infrastructure/config`
- `infrastructure/messaging`
- `infrastructure/security`
- `dto/request`
- `dto/response`
- `dto/internal`

## Суффиксы

- `Entity`
- `Port`
- `Service`
- `Mapper`
- `Factory`
- `Controller`
- `Client`
- `Adapter`
- `Repository`
- `Dto`, `Request`, `Response`
