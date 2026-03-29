package com.olymp.platform.starter.idempotency.config

import org.springframework.boot.context.properties.ConfigurationProperties
import java.time.Duration

enum class ReplayRule {
    EXACT_REQUEST,
}

@ConfigurationProperties("app.idempotency")
data class IdempotencyProperties(
    val enabled: Boolean = true,
    val headerName: String = "Idempotency-Key",
    val ttl: Duration = Duration.ofHours(6),
    val replayRule: ReplayRule = ReplayRule.EXACT_REQUEST,
    val redis: Redis = Redis(),
) {
    data class Redis(
        val enabled: Boolean = false,
        val prefix: String = "idempotency",
    )
}
