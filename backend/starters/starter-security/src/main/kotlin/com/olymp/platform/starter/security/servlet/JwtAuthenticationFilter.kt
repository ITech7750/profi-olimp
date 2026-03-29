package com.olymp.platform.starter.security.servlet

import com.olymp.platform.starter.security.jwt.JwtTokenService
import com.olymp.platform.starter.security.model.PlatformPrincipal
import com.olymp.platform.starter.web.request.RequestContextHolder
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.http.HttpHeaders
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

class JwtAuthenticationFilter(
    private val jwtTokenService: JwtTokenService,
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain,
    ) {
        val token = request.getHeader(HttpHeaders.AUTHORIZATION)
            ?.takeIf { it.startsWith("Bearer ") }
            ?.removePrefix("Bearer ")

        if (token != null) {
            runCatching { jwtTokenService.parse(token) }
                .onSuccess { principal ->
                    if (principal.tokenType == "access") {
                        RequestContextHolder.set(
                            (RequestContextHolder.get() ?: com.olymp.platform.starter.web.request.RequestContext()).copy(
                                userId = principal.userId,
                                username = principal.username,
                                roles = principal.roles,
                            ),
                        )
                        SecurityContextHolder.getContext().authentication = toAuthentication(principal)
                    }
                }
                .onFailure {
                    RequestContextHolder.clear()
                    SecurityContextHolder.clearContext()
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid JWT token")
                    return
                }
        }

        filterChain.doFilter(request, response)
    }

    private fun toAuthentication(principal: PlatformPrincipal) = UsernamePasswordAuthenticationToken(
        principal,
        null,
        principal.roles.map { SimpleGrantedAuthority("ROLE_$it") },
    )
}
