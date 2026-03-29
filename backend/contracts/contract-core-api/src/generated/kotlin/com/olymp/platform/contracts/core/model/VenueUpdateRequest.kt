package com.olymp.platform.contracts.core.model

import jakarta.validation.constraints.NotBlank

data class VenueUpdateRequest(
    @field:NotBlank
    val name: String,
    @field:NotBlank
    val city: String,
)

