package com.olymp.platform.contracts.auth.model

import jakarta.validation.constraints.NotBlank

data class ForgotPasswordRequest(
    @field:NotBlank
    val usernameOrEmail: String,
)
