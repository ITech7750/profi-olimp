# starter-file-storage

Легкий starter для attachment/upload задач в олимпиадных кейсах.

Содержит:

- `FileStoragePort` abstraction;
- `LocalFileStorageAdapter` (файлы + metadata sidecar);
- `AttachmentMetadata`/`StoredFile` модели;
- `MultipartFileStorageSupport` для загрузки из `MultipartFile`;
- `ObjectStorageExtension` как extension-point под S3/MinIO в будущем.

По умолчанию хранит файлы локально в `app.file-storage.root-dir` без тяжелой инфраструктуры.
