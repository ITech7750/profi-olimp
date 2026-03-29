package com.olymp.platform.auth.auth.application.factory

import com.olymp.platform.auth.auth.domain.model.AuthTokenPair
import com.olymp.platform.auth.auth.domain.model.UserAccount
import com.olymp.platform.starter.security.config.JwtProperties
import com.olymp.platform.starter.security.jwt.JwtTokenService
import com.olymp.platform.starter.security.model.PlatformPrincipal
import org.springframework.stereotype.Component

@Component
class TokenFactory(
    private val jwtTokenService: JwtTokenService,
    private val jwtProperties: JwtProperties,
) {
    fun issueTokenPair(userAccount: UserAccount): AuthTokenPair {
        val principal = PlatformPrincipal(
            userId = userAccount.userId,
            username = userAccount.username,
            roles = userAccount.roles,
        )

        return AuthTokenPair(
            accessToken = jwtTokenService.generateAccessToken(principal),
            refreshToken = jwtTokenService.generateRefreshToken(principal),
            expiresInSeconds = jwtProperties.accessTokenTtl.seconds,
        )
    }
}
