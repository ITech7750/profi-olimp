package com.olymp.platform.starter.validation.support

import com.olymp.platform.starter.web.error.ValidationException

object ValidationExceptionSupport {
    fun fail(
        message: String,
        details: Map<String, Any?> = emptyMap(),
    ): Nothing = throw ValidationException(message, details)

    fun require(
        condition: Boolean,
        message: String,
        details: Map<String, Any?> = emptyMap(),
    ) {
        if (!condition) {
            fail(message, details)
        }
    }
}
