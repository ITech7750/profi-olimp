package com.olymp.platform.core.access.infrastructure

import com.olymp.platform.core.access.domain.AppUserEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface AppUserJpaRepository : JpaRepository<AppUserEntity, UUID> {
    fun existsByUsernameIgnoreCase(username: String): Boolean

    fun existsByUsernameIgnoreCaseAndUserIdNot(
        username: String,
        userId: UUID,
    ): Boolean
}
