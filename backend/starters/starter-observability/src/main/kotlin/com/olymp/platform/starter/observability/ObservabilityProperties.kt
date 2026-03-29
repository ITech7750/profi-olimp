package com.olymp.platform.starter.observability

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.observability")
data class ObservabilityProperties(
    val enabled: Boolean = true,
    val serviceName: String = "olymp-platform",
)

