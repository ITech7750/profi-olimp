package com.olymp.platform.contracts.core.model

import java.time.OffsetDateTime
import java.util.UUID

data class BookingSummaryResponse(
    val bookingId: UUID,
    val eventId: UUID,
    val eventTitle: String,
    val venueName: String,
    val customerEmail: String,
    val seatCodes: List<String>,
    val seatCount: Int,
    val status: String,
    val createdAt: OffsetDateTime,
)

