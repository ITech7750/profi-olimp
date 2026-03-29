package com.olymp.platform.gateway.infrastructure.security

import com.olymp.platform.starter.security.config.SecurityProperties
import com.olymp.platform.starter.security.jwt.JwtTokenService
import org.springframework.core.Ordered
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Component
import org.springframework.util.AntPathMatcher
import org.springframework.web.server.ServerWebExchange
import org.springframework.cloud.gateway.filter.GatewayFilterChain
import org.springframework.cloud.gateway.filter.GlobalFilter
import reactor.core.publisher.Mono

@Component
class GatewayJwtFilter(
    private val jwtTokenService: JwtTokenService,
    private val securityProperties: SecurityProperties,
) : GlobalFilter, Ordered {
    private val pathMatcher = AntPathMatcher()

    override fun getOrder(): Int = -50

    override fun filter(
        exchange: ServerWebExchange,
        chain: GatewayFilterChain,
    ): Mono<Void> {
        if (!securityProperties.enabled || isPermitAll(exchange.request.path.value())) {
            return chain.filter(exchange)
        }

        val token = exchange.request.headers.getFirst(HttpHeaders.AUTHORIZATION)
            ?.takeIf { it.startsWith("Bearer ") }
            ?.removePrefix("Bearer ")

        if (token == null) {
            exchange.response.statusCode = HttpStatus.UNAUTHORIZED
            return exchange.response.setComplete()
        }

        val principal = runCatching { jwtTokenService.parse(token) }.getOrElse {
            exchange.response.statusCode = HttpStatus.UNAUTHORIZED
            return exchange.response.setComplete()
        }

        if (principal.tokenType != "access") {
            exchange.response.statusCode = HttpStatus.UNAUTHORIZED
            return exchange.response.setComplete()
        }

        val mutatedRequest = exchange.request.mutate()
            .header("X-User-Id", principal.userId)
            .header("X-User-Name", principal.username)
            .header("X-User-Roles", principal.roles.joinToString(","))
            .build()

        return chain.filter(exchange.mutate().request(mutatedRequest).build())
    }

    private fun isPermitAll(path: String): Boolean = securityProperties.permitAll.any { pattern ->
        pathMatcher.match(pattern, path)
    }
}

