package com.olymp.platform.core.location.application

import com.olymp.platform.core.location.dto.LocationResponse
import com.olymp.platform.core.location.dto.LocationUpsertRequest
import com.olymp.platform.core.location.infrastructure.LocationJpaRepository
import com.olymp.platform.core.organization.domain.OrganizationEntity
import com.olymp.platform.core.organization.infrastructure.OrganizationJpaRepository
import com.olymp.platform.starter.crudjpa.repository.deleteRequired
import com.olymp.platform.starter.crudjpa.repository.getRequired
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import com.olymp.platform.starter.web.paging.toPageResponse
import com.olymp.platform.starter.web.paging.toPageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class LocationService(
    private val locationJpaRepository: LocationJpaRepository,
    private val organizationJpaRepository: OrganizationJpaRepository,
    private val locationMapper: LocationMapper,
) {

    @Transactional
    fun create(request: LocationUpsertRequest): LocationResponse = locationMapper.toResponse(
        locationJpaRepository.save(
            locationMapper.toNewEntity(
                request = request,
                organization = resolveOrganization(request.organizationId),
            ),
        ),
    )

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<LocationResponse> = locationJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(locationMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(locationId: UUID): LocationResponse = locationMapper.toResponse(
        locationJpaRepository.getRequired(locationId, "Location"),
    )

    @Transactional
    fun update(
        locationId: UUID,
        request: LocationUpsertRequest,
    ): LocationResponse {
        val current = locationJpaRepository.getRequired(locationId, "Location")
        return locationMapper.toResponse(
            locationJpaRepository.save(
                locationMapper.applyUpdate(
                    request = request,
                    target = current,
                    organization = resolveOrganization(request.organizationId),
                ),
            ),
        )
    }

    @Transactional
    fun delete(locationId: UUID) {
        locationJpaRepository.deleteRequired(locationId, "Location")
    }

    private fun resolveOrganization(organizationId: UUID?): OrganizationEntity? = organizationId
        ?.let { organizationJpaRepository.getRequired(it, "Organization") }
}
