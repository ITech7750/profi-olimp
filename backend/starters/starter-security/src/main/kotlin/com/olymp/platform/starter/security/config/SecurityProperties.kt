package com.olymp.platform.starter.security.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.security")
data class SecurityProperties(
    val enabled: Boolean = false,
    val permitAll: List<String> = listOf(
        "/actuator/health",
        "/swagger-ui/**",
        "/v3/api-docs/**",
    ),
)

