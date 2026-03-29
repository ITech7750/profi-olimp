package com.olymp.platform.contracts.core.model

import java.time.OffsetDateTime
import java.util.UUID

data class EventResponse(
    val eventId: UUID,
    val venueId: UUID,
    val title: String,
    val startsAt: OffsetDateTime,
    val endsAt: OffsetDateTime,
    val status: String,
)

