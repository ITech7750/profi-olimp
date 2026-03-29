package com.olymp.platform.starter.web.request

data class RequestContext(
    val requestId: String? = null,
    val correlationId: String? = null,
    val userId: String? = null,
    val username: String? = null,
    val roles: Set<String> = emptySet(),
    val organizationId: String? = null,
)

