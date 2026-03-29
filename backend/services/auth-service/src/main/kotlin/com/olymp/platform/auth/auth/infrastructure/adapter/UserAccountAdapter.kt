package com.olymp.platform.auth.auth.infrastructure.adapter

import com.olymp.platform.auth.auth.domain.model.UserAccount
import com.olymp.platform.auth.auth.domain.port.UserAccountPort
import com.olymp.platform.auth.auth.infrastructure.config.AuthUserProperties
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component
import java.util.concurrent.ConcurrentHashMap

@Component
class UserAccountAdapter(
    authUserProperties: AuthUserProperties,
    passwordEncoder: PasswordEncoder,
) : UserAccountPort {
    private val usersById = ConcurrentHashMap<String, UserAccount>()
    private val usernameToUserId = ConcurrentHashMap<String, String>()
    private val emailToUserId = ConcurrentHashMap<String, String>()

    init {
        authUserProperties.users.forEach { configuredUser ->
            save(
                UserAccount(
                    userId = configuredUser.userId,
                    username = configuredUser.username,
                    passwordHash = passwordEncoder.encode(configuredUser.password),
                    roles = configuredUser.roles,
                    fullName = configuredUser.fullName,
                    email = configuredUser.email,
                ),
            )
        }
    }

    override fun findByUsername(username: String): UserAccount? = usernameToUserId[username.normalizeKey()]?.let(usersById::get)

    override fun findByUserId(userId: String): UserAccount? = usersById[userId]

    override fun findByUsernameOrEmail(usernameOrEmail: String): UserAccount? =
        findByUsername(usernameOrEmail) ?: emailToUserId[usernameOrEmail.normalizeKey()]?.let(usersById::get)

    override fun existsByUsername(username: String): Boolean = usernameToUserId.containsKey(username.normalizeKey())

    override fun existsByEmail(email: String): Boolean = emailToUserId.containsKey(email.normalizeKey())

    override fun save(userAccount: UserAccount): UserAccount {
        usersById[userAccount.userId]?.let { current ->
            usernameToUserId.remove(current.username.normalizeKey())
            emailToUserId.remove(current.email.normalizeKey())
        }

        usersById[userAccount.userId] = userAccount
        usernameToUserId[userAccount.username.normalizeKey()] = userAccount.userId
        emailToUserId[userAccount.email.normalizeKey()] = userAccount.userId
        return userAccount
    }

    private fun String.normalizeKey(): String = trim().lowercase()
}
