package com.olymp.platform.starter.idempotency.store

import com.olymp.platform.starter.idempotency.model.IdempotencyRecord
import com.olymp.platform.starter.idempotency.model.IdempotencyStatus
import java.time.Duration
import java.time.Instant
import java.util.concurrent.ConcurrentHashMap

class InMemoryIdempotencyStore : IdempotencyStore {
    private val records = ConcurrentHashMap<String, IdempotencyRecord>()

    override fun begin(
        key: String,
        requestHash: String,
        ttl: Duration,
    ): IdempotencyBeginResult = synchronized(this) {
        cleanupExpired(key)

        val existing = records[key]
        if (existing == null) {
            records[key] = IdempotencyRecord(
                key = key,
                requestHash = requestHash,
                status = IdempotencyStatus.IN_PROGRESS,
                expiresAt = Instant.now().plus(ttl),
            )
            return IdempotencyBeginResult.Proceed
        }

        if (existing.requestHash != requestHash) {
            return IdempotencyBeginResult.Reject("Idempotency-Key уже использован для другого запроса")
        }

        return when (existing.status) {
            IdempotencyStatus.IN_PROGRESS -> IdempotencyBeginResult.Reject("Запрос с таким Idempotency-Key уже выполняется")
            IdempotencyStatus.COMPLETED -> IdempotencyBeginResult.Replay(existing)
        }
    }

    override fun complete(
        key: String,
        requestHash: String,
        responseBody: String,
        httpStatus: Int,
        ttl: Duration,
    ) {
        records[key] = IdempotencyRecord(
            key = key,
            requestHash = requestHash,
            status = IdempotencyStatus.COMPLETED,
            responseBody = responseBody,
            httpStatus = httpStatus,
            expiresAt = Instant.now().plus(ttl),
        )
    }

    override fun fail(
        key: String,
        requestHash: String,
    ) {
        val existing = records[key] ?: return
        if (existing.requestHash == requestHash) {
            records.remove(key)
        }
    }

    private fun cleanupExpired(key: String) {
        val existing = records[key] ?: return
        if (existing.expiresAt.isBefore(Instant.now())) {
            records.remove(key)
        }
    }
}
