package com.olymp.platform.starter.filestorage.config

import org.springframework.boot.context.properties.ConfigurationProperties
import java.nio.file.Path
import java.nio.file.Paths

@ConfigurationProperties("app.file-storage")
data class FileStorageProperties(
    val rootDir: Path = Paths.get(".local/file-storage"),
    val publicBasePath: String = "/files",
)
