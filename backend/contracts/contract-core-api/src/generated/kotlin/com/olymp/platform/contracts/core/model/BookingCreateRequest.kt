package com.olymp.platform.contracts.core.model

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import java.util.UUID

data class BookingCreateRequest(
    @field:NotNull
    val eventId: UUID,
    @field:Email
    val customerEmail: String,
    @field:NotEmpty
    val seatIds: List<UUID>,
)

