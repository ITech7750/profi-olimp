package com.olymp.platform.auth.auth.infrastructure.config

import com.olymp.platform.starter.security.model.RoleConstants
import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.auth")
data class AuthUserProperties(
    val users: List<ConfiguredUser> = defaultUsers(),
) {
    data class ConfiguredUser(
        val userId: String,
        val username: String,
        val password: String,
        val roles: Set<String>,
        val fullName: String = username,
        val email: String = "$username@example.com",
    )

    companion object {
        private fun defaultUsers() = listOf(
            ConfiguredUser("admin-1", "admin", "admin", setOf(RoleConstants.ADMIN), "Администратор", "admin@example.com"),
            ConfiguredUser("user-1", "user", "user", setOf(RoleConstants.USER), "Пользователь", "user@example.com"),
            ConfiguredUser("service-1", "service", "service", setOf(RoleConstants.SERVICE), "Сервисный пользователь", "service@example.com"),
        )
    }
}
