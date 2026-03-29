package com.olymp.platform.starter.security.model

data class PlatformPrincipal(
    val userId: String,
    val username: String,
    val roles: Set<String>,
    val tokenType: String = "access",
)

