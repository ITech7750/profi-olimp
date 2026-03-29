package com.olymp.platform.starter.cqrs.event

import java.time.OffsetDateTime
import java.util.UUID

interface DomainEvent {
    val eventId: UUID
    val aggregateId: String
    val eventType: String
    val occurredAt: OffsetDateTime
}

