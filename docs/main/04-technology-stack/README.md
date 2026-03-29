# 4. Технологии, методы и средства разработки

Этот раздел можно использовать почти без изменений. Обычно меняются только:

- упоминание внешних интеграций;
- специальные библиотеки под конкретный вариант;
- конкретные средства проектирования схем и прототипов.

## 4.1. Базовый backend-стек

- Kotlin `2.1.21`
- Java `21`
- Spring Boot `3.5.3`
- Spring Cloud `2025.0.0`
- Spring Data JPA
- Spring Validation
- Spring Security
- Spring Actuator

Такой стек выбран как зрелый стандарт для быстрого построения REST API, модульной архитектуры, транзакционной бизнес-логики и единообразной интеграции со Spring-экосистемой.

## 4.2. Persistence и БД

- PostgreSQL `16`
- Flyway

PostgreSQL обеспечивает реляционную модель, ограничения целостности, транзакционность, индексы и удобную работу с `uuid` и `timestamptz`.  
Flyway обеспечивает воспроизводимые миграции, быстрый подъем стенда и строгий контроль версий схемы.

## 4.3. Mapping и transport

- MapStruct `1.6.3`
- OpenAPI 3
- OpenAPI Generator `7.18.0`

MapStruct уменьшает объем ручного boilerplate-кода при преобразовании сущностей, DTO и read-моделей.  
OpenAPI и автогенерация нужны для contract-first подхода и синхронизации backend и frontend.

## 4.4. Frontend-стек

- React `19.1.0`
- TypeScript `5.8.3`
- Vite `6.3.5`
- React Router `7.6.0`

Этот стек обеспечивает быстрый локальный старт, типобезопасный клиентский код и удобную сборку как административного интерфейса, так и внешнего модуля.

## 4.5. Инфраструктура

- Docker Compose
- Nginx
- Gradle
- Node.js `22` в docker-сценариях frontend

Docker Compose используется для воспроизводимого локального запуска. Nginx при необходимости выступает единой точкой публикации frontend и backend. Gradle обеспечивает единую сборку backend и контрактного пайплайна.

## 4.6. Platform-модули

Вместо повторной реализации базовых технических аспектов используются platform-модули:

- `starter-web`
- `starter-exception`
- `starter-logging`
- `starter-request-context`
- `starter-security`
- `starter-auth-model`
- `starter-db`
- `starter-jpa`
- `starter-crud-jpa`
- `starter-validation`
- `starter-mapping`
- `starter-openapi`
- `starter-test`

Дополнительные платформенные возможности:

- `starter-cqrs`
- `starter-cache`
- `starter-kafka`
- `starter-observability`
- `starter-idempotency`
- `starter-locking`
- `starter-file-storage`
- `starter-seed-support`
- `starter-contract-client`

## 4.7. Что обычно нужно поправить

- `TODO: если используется платежный шлюз, карта, внешнее хранилище или иная интеграция`
- `TODO: если используется draw.io / Mermaid / Figma / Excalidraw / PlantUML`
- `TODO: если нужны специальные библиотеки под алгоритмическую часть`

## Дополнительный файл раздела

- [template/variant-technology-notes-template.md](template/variant-technology-notes-template.md)
