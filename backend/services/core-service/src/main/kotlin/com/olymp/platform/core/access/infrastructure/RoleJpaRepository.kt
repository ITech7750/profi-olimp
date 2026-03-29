package com.olymp.platform.core.access.infrastructure

import com.olymp.platform.core.access.domain.RoleEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface RoleJpaRepository : JpaRepository<RoleEntity, UUID> {
    fun existsByCodeIgnoreCase(code: String): Boolean

    fun existsByCodeIgnoreCaseAndRoleIdNot(
        code: String,
        roleId: UUID,
    ): Boolean
}
