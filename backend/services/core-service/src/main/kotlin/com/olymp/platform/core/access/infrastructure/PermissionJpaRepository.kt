package com.olymp.platform.core.access.infrastructure

import com.olymp.platform.core.access.domain.PermissionEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PermissionJpaRepository : JpaRepository<PermissionEntity, UUID> {
    fun existsByCodeIgnoreCase(code: String): Boolean

    fun existsByCodeIgnoreCaseAndPermissionIdNot(
        code: String,
        permissionId: UUID,
    ): Boolean
}
