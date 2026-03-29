package com.olymp.platform.auth.auth.application.service

import com.olymp.platform.auth.auth.application.factory.TokenFactory
import com.olymp.platform.auth.auth.application.mapper.AuthResponseMapper
import com.olymp.platform.auth.auth.domain.model.UserAccount
import com.olymp.platform.auth.auth.domain.port.RefreshTokenPort
import com.olymp.platform.auth.auth.domain.port.UserAccountPort
import com.olymp.platform.auth.auth.domain.service.AuthPolicy
import com.olymp.platform.contracts.auth.model.AuthTokenResponse
import com.olymp.platform.contracts.auth.model.CurrentUserResponse
import com.olymp.platform.contracts.auth.model.ForgotPasswordRequest
import com.olymp.platform.contracts.auth.model.LoginRequest
import com.olymp.platform.contracts.auth.model.PasswordResetResponse
import com.olymp.platform.contracts.auth.model.RegisterRequest
import com.olymp.platform.contracts.auth.model.RefreshRequest
import com.olymp.platform.contracts.auth.model.UpdateProfileRequest
import com.olymp.platform.starter.security.model.RoleConstants
import com.olymp.platform.starter.security.config.JwtProperties
import com.olymp.platform.starter.security.current.CurrentUserProvider
import com.olymp.platform.starter.security.jwt.JwtTokenService
import com.olymp.platform.starter.web.error.ConflictException
import com.olymp.platform.starter.web.error.NotFoundException
import com.olymp.platform.starter.web.error.UnauthorizedException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class AuthService(
    private val userAccountPort: UserAccountPort,
    private val refreshTokenPort: RefreshTokenPort,
    private val authPolicy: AuthPolicy,
    private val tokenFactory: TokenFactory,
    private val authResponseMapper: AuthResponseMapper,
    private val passwordEncoder: PasswordEncoder,
    private val jwtTokenService: JwtTokenService,
    private val jwtProperties: JwtProperties,
    private val currentUserProvider: CurrentUserProvider,
) {

    fun login(loginRequest: LoginRequest): AuthTokenResponse {
        val userAccount = userAccountPort.findByUsername(loginRequest.username)
            ?: throw UnauthorizedException("Invalid username or password")

        if (!passwordEncoder.matches(loginRequest.password, userAccount.passwordHash)) {
            throw UnauthorizedException("Invalid username or password")
        }

        val tokenPair = tokenFactory.issueTokenPair(userAccount)
        refreshTokenPort.saveRefreshToken(userAccount.username, tokenPair.refreshToken, jwtProperties.refreshTokenTtl)
        return authResponseMapper.toResponse(tokenPair)
    }

    fun register(registerRequest: RegisterRequest): AuthTokenResponse {
        if (userAccountPort.existsByUsername(registerRequest.username)) {
            throw ConflictException("Пользователь с логином ${registerRequest.username} уже существует")
        }

        if (userAccountPort.existsByEmail(registerRequest.email)) {
            throw ConflictException("Пользователь с email ${registerRequest.email} уже существует")
        }

        val userAccount = userAccountPort.save(
            UserAccount(
                userId = UUID.randomUUID().toString(),
                username = registerRequest.username.trim(),
                passwordHash = passwordEncoder.encode(registerRequest.password),
                roles = setOf(RoleConstants.USER),
                fullName = registerRequest.fullName.trim(),
                email = registerRequest.email.trim().lowercase(),
            ),
        )

        val tokenPair = tokenFactory.issueTokenPair(userAccount)
        refreshTokenPort.saveRefreshToken(userAccount.username, tokenPair.refreshToken, jwtProperties.refreshTokenTtl)
        return authResponseMapper.toResponse(tokenPair)
    }

    fun refresh(refreshRequest: RefreshRequest): AuthTokenResponse {
        val principal = jwtTokenService.parse(refreshRequest.refreshToken)
        if (principal.tokenType != "refresh") {
            throw UnauthorizedException("Provided token is not a refresh token")
        }

        val storedToken = refreshTokenPort.findRefreshToken(principal.username)
        authPolicy.ensureRefreshTokenMatches(storedToken, refreshRequest.refreshToken)

        val userAccount = userAccountPort.findByUsername(principal.username)
            ?: throw UnauthorizedException("User is no longer available")

        val tokenPair = tokenFactory.issueTokenPair(userAccount)
        refreshTokenPort.saveRefreshToken(userAccount.username, tokenPair.refreshToken, jwtProperties.refreshTokenTtl)
        return authResponseMapper.toResponse(tokenPair)
    }

    fun forgotPassword(forgotPasswordRequest: ForgotPasswordRequest): PasswordResetResponse {
        val userAccount = userAccountPort.findByUsernameOrEmail(forgotPasswordRequest.usernameOrEmail.trim())
            ?: throw NotFoundException("Пользователь не найден")

        val temporaryPassword = "temp${(1000..9999).random()}"
        userAccountPort.save(
            userAccount.copy(passwordHash = passwordEncoder.encode(temporaryPassword)),
        )

        return PasswordResetResponse(
            username = userAccount.username,
            temporaryPassword = temporaryPassword,
            message = "Временный пароль выдан в демонстрационном режиме",
        )
    }

    fun me(): CurrentUserResponse {
        val principal = currentUserProvider.getCurrentUser() ?: throw UnauthorizedException("Authentication required")
        val userAccount = userAccountPort.findByUserId(principal.userId)
            ?: throw UnauthorizedException("User is no longer available")
        return authResponseMapper.toCurrentUserResponse(userAccount)
    }

    fun updateProfile(updateProfileRequest: UpdateProfileRequest): CurrentUserResponse {
        val principal = currentUserProvider.getCurrentUser() ?: throw UnauthorizedException("Authentication required")
        val userAccount = userAccountPort.findByUserId(principal.userId)
            ?: throw UnauthorizedException("User is no longer available")

        val normalizedEmail = updateProfileRequest.email.trim().lowercase()
        val emailOwner = userAccountPort.findByUsernameOrEmail(normalizedEmail)
        if (emailOwner != null && emailOwner.userId != userAccount.userId) {
            throw ConflictException("Пользователь с email $normalizedEmail уже существует")
        }

        val updatedUserAccount = userAccountPort.save(
            userAccount.copy(
                fullName = updateProfileRequest.fullName.trim(),
                email = normalizedEmail,
            ),
        )

        return authResponseMapper.toCurrentUserResponse(updatedUserAccount)
    }
}
