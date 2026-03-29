package com.olymp.platform.starter.filestorage.model

import java.time.OffsetDateTime
import java.util.UUID

data class FileUploadRequest(
    val originalFileName: String,
    val contentType: String?,
    val bytes: ByteArray,
)

data class AttachmentMetadata(
    val attachmentId: UUID,
    val originalFileName: String,
    val contentType: String?,
    val sizeBytes: Long,
    val checksumSha256: String,
    val createdAt: OffsetDateTime,
)

data class StoredFile(
    val metadata: AttachmentMetadata,
    val bytes: ByteArray,
)
