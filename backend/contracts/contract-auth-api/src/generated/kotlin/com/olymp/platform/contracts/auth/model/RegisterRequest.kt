package com.olymp.platform.contracts.auth.model

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class RegisterRequest(
    @field:NotBlank
    val username: String,
    @field:NotBlank
    @field:Size(min = 4, max = 120)
    val password: String,
    @field:NotBlank
    val fullName: String,
    @field:Email
    @field:NotBlank
    val email: String,
)
