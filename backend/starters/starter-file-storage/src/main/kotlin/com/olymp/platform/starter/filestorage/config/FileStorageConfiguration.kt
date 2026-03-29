package com.olymp.platform.starter.filestorage.config

import com.olymp.platform.starter.filestorage.local.LocalFileStorageAdapter
import com.olymp.platform.starter.filestorage.port.FileStoragePort
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(FileStorageProperties::class)
class FileStorageConfiguration {
    @Bean
    @ConditionalOnMissingBean(FileStoragePort::class)
    fun localFileStorageAdapter(fileStorageProperties: FileStorageProperties): FileStoragePort =
        LocalFileStorageAdapter(fileStorageProperties)
}
