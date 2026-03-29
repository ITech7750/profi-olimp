package com.olymp.platform.starter.kafka.model

import java.time.OffsetDateTime
import java.util.UUID

data class EventEnvelope<T>(
    val eventId: UUID,
    val eventType: String,
    val source: String,
    val occurredAt: OffsetDateTime,
    val payload: T,
)

