package com.olymp.platform.auth.auth.domain.service

import com.olymp.platform.starter.web.error.UnauthorizedException
import org.springframework.stereotype.Component

@Component
class AuthPolicy {
    fun ensureRefreshTokenMatches(
        storedToken: String?,
        providedToken: String,
    ) {
        if (storedToken == null || storedToken != providedToken) {
            throw UnauthorizedException("Refresh token is invalid or expired")
        }
    }
}

