package com.olymp.platform.core.organization.application

import com.olymp.platform.core.organization.dto.OrganizationResponse
import com.olymp.platform.core.organization.dto.OrganizationUpsertRequest
import com.olymp.platform.core.organization.infrastructure.OrganizationJpaRepository
import com.olymp.platform.starter.crudjpa.repository.deleteRequired
import com.olymp.platform.starter.crudjpa.repository.existsOrConflict
import com.olymp.platform.starter.crudjpa.repository.getRequired
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import com.olymp.platform.starter.web.paging.toPageResponse
import com.olymp.platform.starter.web.paging.toPageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class OrganizationService(
    private val organizationJpaRepository: OrganizationJpaRepository,
    private val organizationMapper: OrganizationMapper,
) {

    @Transactional
    fun create(request: OrganizationUpsertRequest): OrganizationResponse {
        val normalizedName = request.name.trim()
        existsOrConflict(
            exists = organizationJpaRepository.existsByNameIgnoreCase(normalizedName),
            message = "Организация с названием $normalizedName уже существует",
            details = mapOf("name" to normalizedName),
        )

        return organizationMapper.toResponse(
            organizationJpaRepository.save(organizationMapper.toNewEntity(request)),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<OrganizationResponse> = organizationJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(organizationMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(organizationId: UUID): OrganizationResponse = organizationMapper.toResponse(
        organizationJpaRepository.getRequired(organizationId, "Organization"),
    )

    @Transactional
    fun update(
        organizationId: UUID,
        request: OrganizationUpsertRequest,
    ): OrganizationResponse {
        val current = organizationJpaRepository.getRequired(organizationId, "Organization")
        val normalizedName = request.name.trim()
        existsOrConflict(
            exists = organizationJpaRepository.existsByNameIgnoreCaseAndOrganizationIdNot(normalizedName, organizationId),
            message = "Организация с названием $normalizedName уже существует",
            details = mapOf("name" to normalizedName),
        )

        return organizationMapper.toResponse(
            organizationJpaRepository.save(organizationMapper.applyUpdate(request, current)),
        )
    }

    @Transactional
    fun delete(organizationId: UUID) {
        organizationJpaRepository.deleteRequired(organizationId, "Organization")
    }
}
