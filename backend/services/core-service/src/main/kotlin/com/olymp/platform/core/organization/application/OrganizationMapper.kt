package com.olymp.platform.core.organization.application

import com.olymp.platform.core.organization.domain.OrganizationEntity
import com.olymp.platform.core.organization.dto.OrganizationResponse
import com.olymp.platform.core.organization.dto.OrganizationUpsertRequest
import org.springframework.stereotype.Component

@Component
class OrganizationMapper {

    fun toNewEntity(request: OrganizationUpsertRequest): OrganizationEntity = OrganizationEntity(
        name = request.name.trim(),
        shortName = request.shortName?.trim()?.takeIf(String::isNotBlank),
        status = request.status.trim().uppercase(),
    )

    fun applyUpdate(
        request: OrganizationUpsertRequest,
        target: OrganizationEntity,
    ): OrganizationEntity {
        target.name = request.name.trim()
        target.shortName = request.shortName?.trim()?.takeIf(String::isNotBlank)
        target.status = request.status.trim().uppercase()
        return target
    }

    fun toResponse(entity: OrganizationEntity): OrganizationResponse = OrganizationResponse(
        organizationId = entity.organizationId,
        name = entity.name,
        shortName = entity.shortName,
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt,
    )
}
