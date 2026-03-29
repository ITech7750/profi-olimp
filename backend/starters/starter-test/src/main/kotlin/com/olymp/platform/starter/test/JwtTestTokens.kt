package com.olymp.platform.starter.test

import com.olymp.platform.starter.security.config.JwtProperties
import com.olymp.platform.starter.security.jwt.JwtTokenService
import com.olymp.platform.starter.security.model.PlatformPrincipal
import com.olymp.platform.starter.security.model.RoleConstants

object JwtTestTokens {
    private val jwtTokenService = JwtTokenService(
        JwtProperties(secret = "olymp-super-secret-signing-key-change-me"),
    )

    fun adminAccessToken(): String = jwtTokenService.generateAccessToken(
        PlatformPrincipal(
            userId = "admin-1",
            username = "admin",
            roles = setOf(RoleConstants.ADMIN),
        ),
    )
}

