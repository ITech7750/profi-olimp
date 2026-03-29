package com.olymp.platform.starter.idempotency.store

import com.olymp.platform.starter.idempotency.model.IdempotencyRecord
import java.time.Duration

sealed interface IdempotencyBeginResult {
    data object Proceed : IdempotencyBeginResult

    data class Replay(
        val record: IdempotencyRecord,
    ) : IdempotencyBeginResult

    data class Reject(
        val reason: String,
    ) : IdempotencyBeginResult
}

interface IdempotencyStore {
    fun begin(
        key: String,
        requestHash: String,
        ttl: Duration,
    ): IdempotencyBeginResult

    fun complete(
        key: String,
        requestHash: String,
        responseBody: String,
        httpStatus: Int,
        ttl: Duration,
    )

    fun fail(
        key: String,
        requestHash: String,
    )
}
