# 3. Архитектура программного решения

Этот раздел можно использовать почти как готовый текст. Обычно меняются только:

- название предметной области;
- перечисление конкретных сущностей и сценариев;
- описание внешних интеграций;
- несколько доменных абзацев с `TODO`.

## 3.1. Архитектурный базис

Решение построено как модульный монорепозиторий с жестким разделением на три контура:

- `backend` — серверные сервисы, reusable starter-модули и контрактный слой;
- `frontend` — web-приложения и общие пакеты;
- `infra` — Docker Compose, nginx, config-repo и служебные сценарии запуска.

Такой подход позволяет не смешивать прикладной код, платформенный reusable-код и инфраструктурную обвязку. При этом основной объем доработки сосредотачивается в `backend/services/core-service`.

## 3.2. Backend-архитектура

Backend разделен на три группы модулей:

- `backend/services` — runnable-приложения;
- `backend/starters` — общие платформенные библиотеки;
- `backend/contracts` — OpenAPI-контракты и автогенерация transport-слоя.

Ключевой прикладной сервис — `core-service`. Внутри него используется разделение по слоям:

- `controller` — HTTP-вход и адаптация transport-уровня;
- `application` — orchestration use case и транзакционные границы;
- `domain` — сущности, доменные правила, политики и алгоритмы;
- `infrastructure` — repository и внешние адаптеры;
- `dto` — локальные transport-модели там, где они не генерируются контрактом.

Это разделение остается неизменным независимо от предметной области. Меняются только конкретные пакеты фич и их доменные сущности.

## 3.3. Platform-модули и reusable слой

В прикладной реализации повторно используются starter-модули:

- `starter-web` — единый `BaseApiResponse`, paging и web-хелперы;
- `starter-exception` — единый формат ошибок и типовые `404/409`;
- `starter-logging` — базовый логирующий контур;
- `starter-request-context` — `requestId` и контекст запроса;
- `starter-security`, `starter-auth-model` — security и auth-модели;
- `starter-db`, `starter-jpa`, `starter-crud-jpa` — инфраструктура БД и JPA-хелперы;
- `starter-validation` — валидация DTO и кросс-полевые проверки;
- `starter-mapping` — единый MapStruct-конфиг и конвертеры;
- `starter-openapi` — Swagger/OpenAPI bootstrap;
- `starter-test` — тестовый bootstrap.

По варианту задачи дополнительно могут использоваться:

- `starter-cqrs`
- `starter-cache`
- `starter-kafka`
- `starter-observability`
- `starter-idempotency`
- `starter-locking`
- `starter-file-storage`
- `starter-seed-support`
- `starter-contract-client`

## 3.4. Contract-first и кодогенерация

OpenAPI используется как единый источник истины для backend и frontend.

Контракты хранятся в:

- `backend/contracts/contract-common`
- `backend/contracts/contract-auth-api`
- `backend/contracts/contract-core-api`
- `backend/contracts/contract-admin-api`

Генерация централизована в `backend/contracts/contract-generator` через Gradle plugin `olymp.contract-module`.

Используемые задачи генерации:

- `generateServerInterfaces`
- `generateDtoModels`
- `generateApiClient`
- `generateTypeScriptClient`
- `syncGeneratedContracts`
- `syncFrontendClient`

Результат генерации:

- backend: `src/generated/kotlin`
- frontend: `frontend/packages/generated-clients/src/autogen`

Это позволяет не писать transport-модели вручную дважды и снижает риск расхождения backend и frontend.

## 3.5. Frontend-архитектура

Frontend workspace разделен на:

- `frontend/apps/admin-app`
- `frontend/packages/generated-clients`
- `frontend/packages/api-client`
- `frontend/packages/auth-client`
- `frontend/packages/ui-kit`
- `frontend/packages/shared`

Идея остается неизменной:

- приложения содержат только композицию экранов и сценариев;
- общий транспортный слой и generated-клиенты вынесены в пакеты;
- UI-компоненты и утилиты переиспользуются между приложениями.

## 3.6. Инфраструктурный контур

Быстрый запуск осуществляется через `docker compose up --build`.  
Минимальный стенд состоит из PostgreSQL и `core-service`.  
При необходимости можно развернуть расширенный сервисный контур с gateway и auth через `docker-compose.platform.yml`.

## 3.7. Что обычно нужно заменить в этом разделе

- `TODO: название предметной области`
- `TODO: перечень конкретных сущностей`
- `TODO: перечень основных пользовательских сценариев`
- `TODO: перечень внешних интеграций`

## Дополнительные файлы раздела

- [template/variant-overrides-template.md](template/variant-overrides-template.md)
- [reference/system-architecture.mmd](reference/system-architecture.mmd)
- [reference/backend-module-structure.mmd](reference/backend-module-structure.mmd)
- [reference/contract-generation-pipeline.md](reference/contract-generation-pipeline.md)
