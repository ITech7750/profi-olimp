package com.olymp.platform.starter.idempotency.store

import com.fasterxml.jackson.databind.ObjectMapper
import com.olymp.platform.starter.idempotency.config.IdempotencyProperties
import com.olymp.platform.starter.idempotency.model.IdempotencyRecord
import com.olymp.platform.starter.idempotency.model.IdempotencyStatus
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Component
import java.time.Duration
import java.time.Instant

@Component
@ConditionalOnProperty(prefix = "app.idempotency.redis", name = ["enabled"], havingValue = "true")
class RedisIdempotencyStore(
    private val stringRedisTemplate: StringRedisTemplate,
    private val objectMapper: ObjectMapper,
    private val idempotencyProperties: IdempotencyProperties,
) : IdempotencyStore {
    override fun begin(
        key: String,
        requestHash: String,
        ttl: Duration,
    ): IdempotencyBeginResult {
        val namespacedKey = namespaced(key)
        val cachedRaw = stringRedisTemplate.opsForValue().get(namespacedKey)

        if (cachedRaw != null) {
            return resolveExistingRecord(cachedRaw, requestHash)
        }

        val inProgressRecord = IdempotencyRecord(
            key = key,
            requestHash = requestHash,
            status = IdempotencyStatus.IN_PROGRESS,
            expiresAt = Instant.now().plus(ttl),
        )

        val inserted = stringRedisTemplate
            .opsForValue()
            .setIfAbsent(namespacedKey, objectMapper.writeValueAsString(inProgressRecord), ttl)

        if (inserted == true) {
            return IdempotencyBeginResult.Proceed
        }

        val actualRecordRaw = stringRedisTemplate.opsForValue().get(namespacedKey)
            ?: return IdempotencyBeginResult.Proceed

        return resolveExistingRecord(actualRecordRaw, requestHash)
    }

    override fun complete(
        key: String,
        requestHash: String,
        responseBody: String,
        httpStatus: Int,
        ttl: Duration,
    ) {
        val record = IdempotencyRecord(
            key = key,
            requestHash = requestHash,
            status = IdempotencyStatus.COMPLETED,
            responseBody = responseBody,
            httpStatus = httpStatus,
            expiresAt = Instant.now().plus(ttl),
        )
        stringRedisTemplate.opsForValue().set(namespaced(key), objectMapper.writeValueAsString(record), ttl)
    }

    override fun fail(
        key: String,
        requestHash: String,
    ) {
        val namespacedKey = namespaced(key)
        val cachedRaw = stringRedisTemplate.opsForValue().get(namespacedKey) ?: return
        val record = objectMapper.readValue(cachedRaw, IdempotencyRecord::class.java)
        if (record.requestHash == requestHash) {
            stringRedisTemplate.delete(namespacedKey)
        }
    }

    private fun resolveExistingRecord(
        rawRecord: String,
        requestHash: String,
    ): IdempotencyBeginResult {
        val record = objectMapper.readValue(rawRecord, IdempotencyRecord::class.java)
        if (record.requestHash != requestHash) {
            return IdempotencyBeginResult.Reject("Idempotency-Key уже использован для другого запроса")
        }

        return when (record.status) {
            IdempotencyStatus.IN_PROGRESS -> IdempotencyBeginResult.Reject("Запрос с таким Idempotency-Key уже выполняется")
            IdempotencyStatus.COMPLETED -> IdempotencyBeginResult.Replay(record)
        }
    }

    private fun namespaced(key: String): String = "${idempotencyProperties.redis.prefix}:$key"
}
