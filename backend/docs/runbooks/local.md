# Runbook: Локальный запуск

Подготовка:

```bash
infra/scripts/preflight-check.sh
```

Fast:

```bash
./gradlew :backend:services:core-service:bootRun
cd frontend && npm install && npm run dev:admin
```

Platform:

```bash
./gradlew :backend:services:auth-service:bootRun
./gradlew :backend:services:core-service:bootRun
./gradlew :backend:services:gateway-service:bootRun
```

Быстрые служебные операции:

```bash
infra/scripts/db-reset.sh
infra/scripts/db-reseed.sh
infra/scripts/fast-smoke.sh
```
