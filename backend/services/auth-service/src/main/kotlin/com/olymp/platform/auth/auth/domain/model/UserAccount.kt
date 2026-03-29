package com.olymp.platform.auth.auth.domain.model

data class UserAccount(
    val userId: String,
    val username: String,
    val passwordHash: String,
    val roles: Set<String>,
    val fullName: String,
    val email: String,
)
