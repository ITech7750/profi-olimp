package com.olymp.platform.contracts.core.model

import jakarta.validation.constraints.NotBlank

data class SeatCreateRequest(
    @field:NotBlank
    val code: String,
    @field:NotBlank
    val zone: String,
)

