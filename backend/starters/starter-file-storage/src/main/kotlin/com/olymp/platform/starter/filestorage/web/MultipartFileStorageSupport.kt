package com.olymp.platform.starter.filestorage.web

import com.olymp.platform.starter.filestorage.model.FileUploadRequest
import org.springframework.web.multipart.MultipartFile

object MultipartFileStorageSupport {
    fun fromMultipart(file: MultipartFile): FileUploadRequest = FileUploadRequest(
        originalFileName = file.originalFilename ?: "upload.bin",
        contentType = file.contentType,
        bytes = file.bytes,
    )
}
