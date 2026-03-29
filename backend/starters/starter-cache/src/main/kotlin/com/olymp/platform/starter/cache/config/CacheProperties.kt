package com.olymp.platform.starter.cache.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.cache.redis")
data class CacheProperties(
    val enabled: Boolean = false,
    val prefix: String = "olymp",
)

