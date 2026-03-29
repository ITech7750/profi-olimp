package com.olymp.platform.starter.filestorage.local

import com.olymp.platform.starter.filestorage.config.FileStorageProperties
import com.olymp.platform.starter.filestorage.model.AttachmentMetadata
import com.olymp.platform.starter.filestorage.model.FileUploadRequest
import com.olymp.platform.starter.filestorage.model.StoredFile
import com.olymp.platform.starter.filestorage.port.FileStoragePort
import com.olymp.platform.starter.web.error.NotFoundException
import java.nio.file.Files
import java.nio.file.Path
import java.security.MessageDigest
import java.time.OffsetDateTime
import java.util.Properties
import java.util.UUID

class LocalFileStorageAdapter(
    private val fileStorageProperties: FileStorageProperties,
) : FileStoragePort {
    override fun upload(request: FileUploadRequest): AttachmentMetadata {
        ensureStorageDir()

        val attachmentId = UUID.randomUUID()
        val metadata = AttachmentMetadata(
            attachmentId = attachmentId,
            originalFileName = request.originalFileName,
            contentType = request.contentType,
            sizeBytes = request.bytes.size.toLong(),
            checksumSha256 = checksum(request.bytes),
            createdAt = OffsetDateTime.now(),
        )

        Files.write(filePath(attachmentId), request.bytes)
        writeMetadata(metadata)

        return metadata
    }

    override fun download(attachmentId: UUID): StoredFile {
        val metadata = metadata(attachmentId)
        val bytes = runCatching { Files.readAllBytes(filePath(attachmentId)) }
            .getOrElse { throw NotFoundException("Attachment $attachmentId was not found") }

        return StoredFile(metadata = metadata, bytes = bytes)
    }

    override fun delete(attachmentId: UUID) {
        Files.deleteIfExists(filePath(attachmentId))
        Files.deleteIfExists(metaPath(attachmentId))
    }

    override fun metadata(attachmentId: UUID): AttachmentMetadata {
        val path = metaPath(attachmentId)
        if (!Files.exists(path)) {
            throw NotFoundException("Attachment $attachmentId was not found")
        }

        val properties = Properties()
        Files.newInputStream(path).use(properties::load)

        return AttachmentMetadata(
            attachmentId = attachmentId,
            originalFileName = properties.getProperty("originalFileName", "file.bin"),
            contentType = properties.getProperty("contentType"),
            sizeBytes = properties.getProperty("sizeBytes", "0").toLong(),
            checksumSha256 = properties.getProperty("checksumSha256", ""),
            createdAt = OffsetDateTime.parse(properties.getProperty("createdAt")),
        )
    }

    private fun ensureStorageDir() {
        Files.createDirectories(fileStorageProperties.rootDir)
    }

    private fun filePath(attachmentId: UUID): Path = fileStorageProperties.rootDir.resolve("$attachmentId.bin")

    private fun metaPath(attachmentId: UUID): Path = fileStorageProperties.rootDir.resolve("$attachmentId.meta")

    private fun writeMetadata(metadata: AttachmentMetadata) {
        val properties = Properties()
        properties["originalFileName"] = metadata.originalFileName
        metadata.contentType?.let { properties["contentType"] = it }
        properties["sizeBytes"] = metadata.sizeBytes.toString()
        properties["checksumSha256"] = metadata.checksumSha256
        properties["createdAt"] = metadata.createdAt.toString()

        Files.newOutputStream(metaPath(metadata.attachmentId)).use { output ->
            properties.store(output, "attachment metadata")
        }
    }

    private fun checksum(bytes: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256")
        return digest
            .digest(bytes)
            .joinToString("") { byte -> "%02x".format(byte) }
    }
}
