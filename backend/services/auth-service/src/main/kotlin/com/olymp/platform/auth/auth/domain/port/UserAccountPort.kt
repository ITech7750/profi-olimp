package com.olymp.platform.auth.auth.domain.port

import com.olymp.platform.auth.auth.domain.model.UserAccount

interface UserAccountPort {
    fun findByUsername(username: String): UserAccount?

    fun findByUserId(userId: String): UserAccount?

    fun findByUsernameOrEmail(usernameOrEmail: String): UserAccount?

    fun existsByUsername(username: String): Boolean

    fun existsByEmail(email: String): Boolean

    fun save(userAccount: UserAccount): UserAccount
}
