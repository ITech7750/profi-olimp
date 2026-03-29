package com.olymp.platform.core.location.application

import com.olymp.platform.core.location.domain.LocationEntity
import com.olymp.platform.core.location.dto.LocationResponse
import com.olymp.platform.core.location.dto.LocationUpsertRequest
import com.olymp.platform.core.organization.domain.OrganizationEntity
import org.springframework.stereotype.Component

@Component
class LocationMapper {

    fun toNewEntity(
        request: LocationUpsertRequest,
        organization: OrganizationEntity?,
    ): LocationEntity = LocationEntity(
        organization = organization,
        name = request.name.trim(),
        city = request.city.trim(),
        address = request.address.trim(),
        status = request.status.trim().uppercase(),
    )

    fun applyUpdate(
        request: LocationUpsertRequest,
        target: LocationEntity,
        organization: OrganizationEntity?,
    ): LocationEntity {
        target.organization = organization
        target.name = request.name.trim()
        target.city = request.city.trim()
        target.address = request.address.trim()
        target.status = request.status.trim().uppercase()
        return target
    }

    fun toResponse(entity: LocationEntity): LocationResponse = LocationResponse(
        locationId = entity.locationId,
        organizationId = entity.organization?.organizationId,
        organizationName = entity.organization?.name,
        name = entity.name,
        city = entity.city,
        address = entity.address,
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt,
    )
}
