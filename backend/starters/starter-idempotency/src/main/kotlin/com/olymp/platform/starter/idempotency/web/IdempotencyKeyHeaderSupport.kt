package com.olymp.platform.starter.idempotency.web

import com.olymp.platform.starter.idempotency.config.IdempotencyProperties
import jakarta.servlet.http.HttpServletRequest
import org.springframework.stereotype.Component

@Component
class IdempotencyKeyHeaderSupport(
    private val idempotencyProperties: IdempotencyProperties,
) {
    fun extract(request: HttpServletRequest): String? = request.getHeader(idempotencyProperties.headerName)
}
