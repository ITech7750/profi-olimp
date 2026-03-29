package com.olymp.platform.auth.auth.controller

import com.olymp.platform.auth.auth.application.service.AuthService
import com.olymp.platform.contracts.auth.model.AuthTokenResponse
import com.olymp.platform.contracts.auth.model.CurrentUserResponse
import com.olymp.platform.contracts.auth.model.ForgotPasswordRequest
import com.olymp.platform.contracts.auth.model.LoginRequest
import com.olymp.platform.contracts.auth.model.PasswordResetResponse
import com.olymp.platform.contracts.auth.model.RegisterRequest
import com.olymp.platform.contracts.auth.model.RefreshRequest
import com.olymp.platform.contracts.auth.model.UpdateProfileRequest
import com.olymp.platform.contracts.auth.server.AuthApiContract
import com.olymp.platform.starter.web.api.BaseApiResponse
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class AuthController(
    private val authService: AuthService,
) : AuthApiContract {

    override fun login(
        @Valid @RequestBody loginRequest: LoginRequest,
    ): BaseApiResponse<AuthTokenResponse> = BaseApiResponse.success(authService.login(loginRequest))

    override fun register(
        @Valid @RequestBody registerRequest: RegisterRequest,
    ): BaseApiResponse<AuthTokenResponse> = BaseApiResponse.success(authService.register(registerRequest))

    override fun refresh(
        @Valid @RequestBody refreshRequest: RefreshRequest,
    ): BaseApiResponse<AuthTokenResponse> = BaseApiResponse.success(authService.refresh(refreshRequest))

    override fun forgotPassword(
        @Valid @RequestBody forgotPasswordRequest: ForgotPasswordRequest,
    ): BaseApiResponse<PasswordResetResponse> = BaseApiResponse.success(authService.forgotPassword(forgotPasswordRequest))

    override fun me(): BaseApiResponse<CurrentUserResponse> = BaseApiResponse.success(authService.me())

    override fun updateProfile(
        @Valid @RequestBody updateProfileRequest: UpdateProfileRequest,
    ): BaseApiResponse<CurrentUserResponse> = BaseApiResponse.success(authService.updateProfile(updateProfileRequest))
}
