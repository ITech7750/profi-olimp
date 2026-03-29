package com.olymp.platform.starter.logging

import com.olymp.platform.starter.web.request.RequestContextHolder
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.slf4j.MDC
import org.springframework.web.filter.OncePerRequestFilter

class RequestLoggingFilter(
    private val loggingProperties: LoggingProperties,
) : OncePerRequestFilter(), LoggingSupport {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain,
    ) {
        if (!loggingProperties.enabled) {
            filterChain.doFilter(request, response)
            return
        }

        val startNanos = System.nanoTime()
        val requestContext = RequestContextHolder.get()

        requestContext?.requestId?.let { MDC.put(MdcKeys.REQUEST_ID, it) }
        requestContext?.correlationId?.let { MDC.put(MdcKeys.CORRELATION_ID, it) }
        requestContext?.userId?.let { MDC.put(MdcKeys.USER_ID, it) }
        requestContext?.username?.let { MDC.put(MdcKeys.USERNAME, it) }
        requestContext?.organizationId?.let { MDC.put(MdcKeys.ORGANIZATION_ID, it) }

        try {
            filterChain.doFilter(request, response)
        } finally {
            val elapsedMillis = (System.nanoTime() - startNanos) / 1_000_000
            log.info(
                "http_request method={} path={} status={} durationMs={}",
                request.method,
                request.requestURI,
                response.status,
                elapsedMillis,
            )
            MDC.clear()
        }
    }
}

