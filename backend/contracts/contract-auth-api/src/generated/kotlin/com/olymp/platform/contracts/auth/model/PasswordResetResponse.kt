package com.olymp.platform.contracts.auth.model

data class PasswordResetResponse(
    val username: String,
    val temporaryPassword: String,
    val message: String,
)
