# Обзор backend-архитектуры

Backend-контур разделен на три категории модулей:

1. `backend/services` — runnable backend-приложения.
2. `backend/starters` — reusable backend-библиотеки.
3. `backend/contracts` — OpenAPI контракты и автогенерация.
4. `backend/templates` — scaffold-ready template packs.
5. `infra/scripts` — быстрый scaffolding, preflight и smoke automation.

Такое разделение нужно для того, чтобы основной сервис для олимпиадной доработки оставался компактным, а reusable code и контрактный слой не размазывались по всему репозиторию.

Главный practical rule:

- почти вся предметная доработка происходит в `backend/services/core-service`.
