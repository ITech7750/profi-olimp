package com.olymp.platform.starter.web.error

import java.time.OffsetDateTime

data class ApiError(
    val timestamp: OffsetDateTime,
    val code: ErrorCode,
    val message: String,
    val path: String,
    val requestId: String?,
    val details: Map<String, Any?> = emptyMap(),
)

