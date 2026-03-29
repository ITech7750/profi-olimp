package com.olymp.platform.starter.idempotency.model

import java.time.Instant

enum class IdempotencyStatus {
    IN_PROGRESS,
    COMPLETED,
}

data class IdempotencyRecord(
    val key: String,
    val requestHash: String,
    val status: IdempotencyStatus,
    val responseBody: String? = null,
    val httpStatus: Int? = null,
    val createdAt: Instant = Instant.now(),
    val expiresAt: Instant,
)
