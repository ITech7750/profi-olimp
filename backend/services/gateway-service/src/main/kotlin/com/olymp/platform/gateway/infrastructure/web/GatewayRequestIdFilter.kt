package com.olymp.platform.gateway.infrastructure.web

import org.springframework.cloud.gateway.filter.GatewayFilterChain
import org.springframework.cloud.gateway.filter.GlobalFilter
import org.springframework.core.Ordered
import org.springframework.http.server.reactive.ServerHttpRequest
import org.springframework.stereotype.Component
import org.springframework.web.server.ServerWebExchange
import reactor.core.publisher.Mono
import java.util.UUID

@Component
class GatewayRequestIdFilter : GlobalFilter, Ordered {
    override fun getOrder(): Int = Ordered.HIGHEST_PRECEDENCE

    override fun filter(
        exchange: ServerWebExchange,
        chain: GatewayFilterChain,
    ): Mono<Void> {
        val requestId = exchange.request.headers.getFirst("X-Request-Id") ?: UUID.randomUUID().toString()
        val mutatedRequest: ServerHttpRequest = exchange.request.mutate()
            .header("X-Request-Id", requestId)
            .header("X-Correlation-Id", requestId)
            .build()

        exchange.response.headers.add("X-Request-Id", requestId)
        exchange.response.headers.add("X-Correlation-Id", requestId)

        return chain.filter(exchange.mutate().request(mutatedRequest).build())
    }
}

