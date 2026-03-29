package com.olymp.platform.auth.auth.domain.port

import java.time.Duration

interface RefreshTokenPort {
    fun saveRefreshToken(
        username: String,
        token: String,
        ttl: Duration,
    )

    fun findRefreshToken(username: String): String?
}

