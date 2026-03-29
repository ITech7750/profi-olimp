package com.olymp.platform.contracts.common.model

import java.time.OffsetDateTime

data class ApiError(
    val timestamp: OffsetDateTime,
    val code: String,
    val message: String,
    val path: String,
    val requestId: String?,
    val details: Map<String, Any?> = emptyMap(),
)

