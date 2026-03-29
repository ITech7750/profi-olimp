# Runbook: Platform mode

Состав:

- `postgres`
- `auth-service`
- `gateway-service`
- `core-service`
- `admin-app`
- optional `nginx`

Команды:

```bash
docker compose -f docker-compose.platform.yml up --build
docker compose -f docker-compose.platform.yml --profile proxy up --build
```
