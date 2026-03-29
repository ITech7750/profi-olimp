package com.olymp.platform.starter.logging

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.logging.http")
data class LoggingProperties(
    val enabled: Boolean = true,
)

