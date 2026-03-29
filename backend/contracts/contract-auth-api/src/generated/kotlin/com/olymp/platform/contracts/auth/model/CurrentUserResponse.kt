package com.olymp.platform.contracts.auth.model

data class CurrentUserResponse(
    val userId: String,
    val username: String,
    val fullName: String,
    val email: String,
    val roles: List<String>,
)
