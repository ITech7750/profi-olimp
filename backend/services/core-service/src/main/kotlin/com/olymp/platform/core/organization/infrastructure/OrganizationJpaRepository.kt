package com.olymp.platform.core.organization.infrastructure

import com.olymp.platform.core.organization.domain.OrganizationEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface OrganizationJpaRepository : JpaRepository<OrganizationEntity, UUID> {
    fun existsByNameIgnoreCase(name: String): Boolean

    fun existsByNameIgnoreCaseAndOrganizationIdNot(
        name: String,
        organizationId: UUID,
    ): Boolean
}
