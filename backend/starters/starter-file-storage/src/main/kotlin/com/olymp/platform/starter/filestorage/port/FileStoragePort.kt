package com.olymp.platform.starter.filestorage.port

import com.olymp.platform.starter.filestorage.model.AttachmentMetadata
import com.olymp.platform.starter.filestorage.model.FileUploadRequest
import com.olymp.platform.starter.filestorage.model.StoredFile
import java.util.UUID

interface FileStoragePort {
    fun upload(request: FileUploadRequest): AttachmentMetadata

    fun download(attachmentId: UUID): StoredFile

    fun delete(attachmentId: UUID)

    fun metadata(attachmentId: UUID): AttachmentMetadata
}
