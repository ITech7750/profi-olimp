package com.olymp.platform.contracts.core.model

import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty

data class VenueCreateRequest(
    @field:NotBlank
    val name: String,
    @field:NotBlank
    val city: String,
    @field:Valid
    @field:NotEmpty
    val seats: List<SeatCreateRequest>,
)

