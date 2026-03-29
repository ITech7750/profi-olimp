# starter-seed-support

Starter для repeatable загрузки reference/demo данных.

Содержит:

- `DataSeed` интерфейс;
- `SeedRunner` c mode-переключателем (`REFERENCE`, `DEMO`, `FULL`);
- profile-based toggle через `app.seed.run-on-profiles`;
- `SeedExecutionSupport.repeatable(...)` для единообразного запуска seed-блоков.

Ключевые настройки:

- `app.seed.enabled`
- `app.seed.mode`
- `app.seed.fail-fast`
- `app.seed.run-on-profiles`
