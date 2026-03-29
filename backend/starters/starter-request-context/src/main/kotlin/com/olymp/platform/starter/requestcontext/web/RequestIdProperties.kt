package com.olymp.platform.starter.web.request

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.request-id")
data class RequestIdProperties(
    val headerName: String = "X-Request-Id",
    val correlationHeaderName: String = "X-Correlation-Id",
    val userIdHeaderName: String = "X-User-Id",
    val usernameHeaderName: String = "X-User-Name",
    val rolesHeaderName: String = "X-User-Roles",
    val organizationHeaderName: String = "X-Organization-Id",
)
