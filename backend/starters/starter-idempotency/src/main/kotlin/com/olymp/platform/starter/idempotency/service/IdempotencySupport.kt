package com.olymp.platform.starter.idempotency.service

import com.fasterxml.jackson.databind.ObjectMapper
import com.olymp.platform.starter.idempotency.config.IdempotencyProperties
import com.olymp.platform.starter.idempotency.store.IdempotencyBeginResult
import com.olymp.platform.starter.idempotency.store.IdempotencyStore
import com.olymp.platform.starter.web.error.ConflictException
import org.springframework.stereotype.Component
import java.security.MessageDigest

data class IdempotentResult<T>(
    val payload: T,
    val replayed: Boolean,
)

@Component
class IdempotencySupport(
    private val idempotencyStore: IdempotencyStore,
    private val idempotencyProperties: IdempotencyProperties,
    private val objectMapper: ObjectMapper,
) {
    fun <T : Any> execute(
        idempotencyKey: String?,
        requestPayload: Any?,
        responseClass: Class<T>,
        successStatus: Int = 200,
        action: () -> T,
    ): IdempotentResult<T> {
        val sanitizedKey = idempotencyKey?.trim()
        if (!idempotencyProperties.enabled || sanitizedKey.isNullOrBlank()) {
            return IdempotentResult(payload = action(), replayed = false)
        }

        val requestHash = sha256(objectMapper.writeValueAsString(requestPayload ?: emptyMap<String, Any>()))
        return when (val beginResult = idempotencyStore.begin(sanitizedKey, requestHash, idempotencyProperties.ttl)) {
            IdempotencyBeginResult.Proceed -> executeAndPersist(
                idempotencyKey = sanitizedKey,
                requestHash = requestHash,
                successStatus = successStatus,
                action = action,
            )

            is IdempotencyBeginResult.Replay -> {
                val body = beginResult.record.responseBody
                    ?: throw ConflictException("Idempotency-Key найден, но ответ еще не готов")

                IdempotentResult(
                    payload = objectMapper.readValue(body, responseClass),
                    replayed = true,
                )
            }

            is IdempotencyBeginResult.Reject -> throw ConflictException(beginResult.reason)
        }
    }

    private fun <T : Any> executeAndPersist(
        idempotencyKey: String,
        requestHash: String,
        successStatus: Int,
        action: () -> T,
    ): IdempotentResult<T> = try {
        val payload = action()
        val serialized = objectMapper.writeValueAsString(payload)

        idempotencyStore.complete(
            key = idempotencyKey,
            requestHash = requestHash,
            responseBody = serialized,
            httpStatus = successStatus,
            ttl = idempotencyProperties.ttl,
        )

        IdempotentResult(payload = payload, replayed = false)
    } catch (ex: Exception) {
        idempotencyStore.fail(idempotencyKey, requestHash)
        throw ex
    }

    fun extractKey(headers: Map<String, String>): String? = headers[idempotencyProperties.headerName]

    private fun sha256(value: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        return digest
            .digest(value.toByteArray())
            .joinToString("") { byte -> "%02x".format(byte) }
    }
}
