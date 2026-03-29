package com.olymp.platform.auth.auth.domain.model

data class AuthTokenPair(
    val accessToken: String,
    val refreshToken: String,
    val expiresInSeconds: Long,
)

