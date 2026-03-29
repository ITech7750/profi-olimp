package com.olymp.platform.contracts.core.model

import java.time.OffsetDateTime
import java.util.UUID

data class BookingResponse(
    val bookingId: UUID,
    val eventId: UUID,
    val customerEmail: String,
    val status: String,
    val seatIds: List<UUID>,
    val seatCodes: List<String>,
    val createdAt: OffsetDateTime?,
)

