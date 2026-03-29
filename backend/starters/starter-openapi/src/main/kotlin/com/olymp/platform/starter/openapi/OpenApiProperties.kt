package com.olymp.platform.starter.openapi

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.openapi")
data class OpenApiProperties(
    val title: String = "Olymp Platform API",
    val description: String = "Contest-ready API baseline",
    val version: String = "v1",
)

