package com.olymp.platform.starter.security.jwt

import com.olymp.platform.starter.security.config.JwtProperties
import com.olymp.platform.starter.security.model.PlatformPrincipal
import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Component
import java.nio.charset.StandardCharsets
import java.time.Instant
import java.util.Date
import javax.crypto.SecretKey

@Component
class JwtTokenService(
    private val jwtProperties: JwtProperties,
) {
    private val signingKey: SecretKey = Keys.hmacShaKeyFor(jwtProperties.secret.toByteArray(StandardCharsets.UTF_8))

    fun generateAccessToken(principal: PlatformPrincipal): String = createToken(principal, "access", jwtProperties.accessTokenTtl.toMillis())

    fun generateRefreshToken(principal: PlatformPrincipal): String = createToken(principal, "refresh", jwtProperties.refreshTokenTtl.toMillis())

    fun parse(token: String): PlatformPrincipal {
        val claims = parseClaims(token)
        val roles = (claims["roles"] as? Collection<*>)?.map { it.toString() }?.toSet().orEmpty()
        val tokenType = claims["token_type"]?.toString() ?: "access"

        return PlatformPrincipal(
            userId = claims.subject,
            username = claims["username"]?.toString().orEmpty(),
            roles = roles,
            tokenType = tokenType,
        )
    }

    fun parseClaims(token: String): Claims = Jwts.parser()
        .verifyWith(signingKey)
        .build()
        .parseSignedClaims(token)
        .payload

    private fun createToken(
        principal: PlatformPrincipal,
        tokenType: String,
        ttlMillis: Long,
    ): String {
        val now = Instant.now()
        return Jwts.builder()
            .issuer(jwtProperties.issuer)
            .subject(principal.userId)
            .claim("username", principal.username)
            .claim("roles", principal.roles.toList())
            .claim("token_type", tokenType)
            .issuedAt(Date.from(now))
            .expiration(Date.from(now.plusMillis(ttlMillis)))
            .signWith(signingKey)
            .compact()
    }
}

