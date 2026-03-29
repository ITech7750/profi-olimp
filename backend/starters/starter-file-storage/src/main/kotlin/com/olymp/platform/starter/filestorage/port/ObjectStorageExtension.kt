package com.olymp.platform.starter.filestorage.port

interface ObjectStorageExtension {
    fun uploadObject(
        key: String,
        bytes: ByteArray,
        contentType: String?,
    ): String

    fun downloadObject(key: String): ByteArray

    fun deleteObject(key: String)
}
