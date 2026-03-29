package com.olymp.platform.contracts.auth.model

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UpdateProfileRequest(
    @field:NotBlank
    val fullName: String,
    @field:Email
    @field:NotBlank
    val email: String,
)
