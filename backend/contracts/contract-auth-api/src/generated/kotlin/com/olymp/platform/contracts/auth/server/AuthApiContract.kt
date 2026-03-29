package com.olymp.platform.contracts.auth.server

import com.olymp.platform.contracts.auth.model.AuthTokenResponse
import com.olymp.platform.contracts.auth.model.CurrentUserResponse
import com.olymp.platform.contracts.auth.model.ForgotPasswordRequest
import com.olymp.platform.contracts.auth.model.LoginRequest
import com.olymp.platform.contracts.auth.model.PasswordResetResponse
import com.olymp.platform.contracts.auth.model.RegisterRequest
import com.olymp.platform.contracts.auth.model.RefreshRequest
import com.olymp.platform.contracts.auth.model.UpdateProfileRequest
import com.olymp.platform.contracts.common.model.BaseApiResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping

@RequestMapping("/auth")
@Tag(name = "Auth API", description = "API аутентификации и выдачи JWT")
interface AuthApiContract {

    @PostMapping("/login")
    @Operation(summary = "Вход пользователя", description = "Выдает access и refresh token")
    fun login(
        @Valid @RequestBody loginRequest: LoginRequest,
    ): BaseApiResponse<AuthTokenResponse>

    @PostMapping("/register")
    @Operation(summary = "Регистрация пользователя", description = "Создает пользователя и сразу выдает token pair")
    fun register(
        @Valid @RequestBody registerRequest: RegisterRequest,
    ): BaseApiResponse<AuthTokenResponse>

    @PostMapping("/refresh")
    @Operation(summary = "Обновление токена", description = "Обновляет access token по refresh token")
    fun refresh(
        @Valid @RequestBody refreshRequest: RefreshRequest,
    ): BaseApiResponse<AuthTokenResponse>

    @PostMapping("/forgot-password")
    @Operation(summary = "Сброс пароля", description = "В демонстрационном режиме возвращает временный пароль")
    fun forgotPassword(
        @Valid @RequestBody forgotPasswordRequest: ForgotPasswordRequest,
    ): BaseApiResponse<PasswordResetResponse>

    @GetMapping("/me")
    @Operation(summary = "Текущий пользователь", description = "Возвращает контекст текущего пользователя")
    fun me(): BaseApiResponse<CurrentUserResponse>

    @PutMapping("/me/profile")
    @Operation(summary = "Обновление профиля", description = "Обновляет имя и email текущего пользователя")
    fun updateProfile(
        @Valid @RequestBody updateProfileRequest: UpdateProfileRequest,
    ): BaseApiResponse<CurrentUserResponse>
}
