package com.olymp.platform.starter.security.config

import org.springframework.boot.context.properties.ConfigurationProperties
import java.time.Duration

@ConfigurationProperties("app.security.jwt")
data class JwtProperties(
    val secret: String = "olymp-super-secret-signing-key-change-me",
    val issuer: String = "olymp-platform",
    val accessTokenTtl: Duration = Duration.ofMinutes(15),
    val refreshTokenTtl: Duration = Duration.ofDays(7),
)

