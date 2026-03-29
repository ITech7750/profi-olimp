package com.olymp.platform.starter.web.request

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.web.filter.OncePerRequestFilter
import java.util.UUID

class RequestIdFilter(
    private val requestIdProperties: RequestIdProperties,
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain,
    ) {
        val requestId = request.getHeader(requestIdProperties.headerName)
            ?.takeIf(String::isNotBlank)
            ?: UUID.randomUUID().toString()
        val correlationId = request.getHeader(requestIdProperties.correlationHeaderName)
            ?.takeIf(String::isNotBlank)
            ?: requestId

        RequestContextHolder.set(
            RequestContext(
                requestId = requestId,
                correlationId = correlationId,
                userId = request.getHeader(requestIdProperties.userIdHeaderName),
                username = request.getHeader(requestIdProperties.usernameHeaderName),
                roles = request.getHeader(requestIdProperties.rolesHeaderName)
                    ?.split(",")
                    ?.map(String::trim)
                    ?.filter(String::isNotBlank)
                    ?.toSet()
                    .orEmpty(),
                organizationId = request.getHeader(requestIdProperties.organizationHeaderName),
            ),
        )
        response.setHeader(requestIdProperties.headerName, requestId)
        response.setHeader(requestIdProperties.correlationHeaderName, correlationId)

        try {
            filterChain.doFilter(request, response)
        } finally {
            RequestContextHolder.clear()
        }
    }
}

