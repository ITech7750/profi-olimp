# Olymp Platform Kit

`Olymp Platform Kit` — монорепозиторий решения для задач по программной инженерии с разделением на `backend`, `frontend` и `infra`.

## Основной контур

- `backend/services/auth-service` — аутентификация, регистрация, восстановление пароля, профиль пользователя.
- `backend/services/core-service` — API предметной области + CRUD-модули `organization/location/bank/account/access`.
- `frontend/apps/admin-app` — готовый web-интерфейс: вход, регистрация, забыли пароль, профиль, справочники и доступ.
- `backend/starters` и `backend/contracts` — общие платформенные модули и контрактный слой.

## Быстрый запуск

```bash
cp .env.example .env
docker compose up --build
```

После старта:

- admin UI: `http://localhost:4173`
- auth-service: `http://localhost:8082`
- core-service: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

Демо-учетные записи:

- `admin / admin`
- `user / user`

Параметры локальной БД:

- база: `latit`
- пользователь: `admin`
- пароль: `1357`

Что уже готово во frontend:

- `/login`
- `/register`
- `/forgot-password`
- `/profile`
- `/reference-admin`

Локальный запуск frontend без Docker:

```bash
cd frontend
npm install
npm run dev:admin
```

После этого интерфейс будет доступен на `http://localhost:5173` или на порту, который покажет Vite.

Локальные default-порты при запуске сервисов из IDE:

- `core-service` — `8081`
- `auth-service` — `8082`
- `gateway-service` — `8083`

Example-миграции отключены по умолчанию и не участвуют в основном старте `core-service`.

## Документация для сдачи

Центральная точка входа:

- [docs/main/README.md](docs/main/README.md)

Основные документы:

- [solution-report-template.md](docs/main/solution-report-template.md)
- [solution-report-template.docx](docs/main/solution-report-template.docx)
- [task-pack/README.md](docs/main/task-pack/README.md)
- [task-pack/backend-reference.kt](docs/main/task-pack/backend-reference.kt)
- [task-pack/frontend-reference.tsx](docs/main/task-pack/frontend-reference.tsx)

## Структура репозитория

```text
.
├── backend
│   ├── services
│   ├── starters
│   └── contracts
├── frontend
│   ├── apps
│   └── packages
├── infra
│   ├── docker
│   ├── nginx
│   ├── config-repo
│   └── scripts
└── docs
    └── main
```

Архив для сдачи собирается командой `infra/scripts/package-submission.sh`.
