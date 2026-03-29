package com.olymp.platform.contracts.auth.model

data class AuthTokenResponse(
    val accessToken: String,
    val refreshToken: String,
    val tokenType: String,
    val expiresInSeconds: Long,
)

