package com.olymp.platform.core.organization.controller

import com.olymp.platform.core.organization.application.OrganizationService
import com.olymp.platform.core.organization.dto.OrganizationResponse
import com.olymp.platform.core.organization.dto.OrganizationUpsertRequest
import com.olymp.platform.starter.web.api.BaseApiResponse
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import jakarta.validation.Valid
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@Validated
@RestController
@RequestMapping("/api/core/organizations")
class OrganizationController(
    private val organizationService: OrganizationService,
) {

    @GetMapping
    fun listOrganizations(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<OrganizationResponse>> = BaseApiResponse.success(
        organizationService.list(pageQuery),
    )

    @PostMapping
    fun createOrganization(
        @Valid @RequestBody request: OrganizationUpsertRequest,
    ): BaseApiResponse<OrganizationResponse> = BaseApiResponse.success(
        organizationService.create(request),
    )

    @GetMapping("/{organizationId}")
    fun getOrganization(
        @PathVariable organizationId: UUID,
    ): BaseApiResponse<OrganizationResponse> = BaseApiResponse.success(
        organizationService.get(organizationId),
    )

    @PutMapping("/{organizationId}")
    fun updateOrganization(
        @PathVariable organizationId: UUID,
        @Valid @RequestBody request: OrganizationUpsertRequest,
    ): BaseApiResponse<OrganizationResponse> = BaseApiResponse.success(
        organizationService.update(organizationId, request),
    )

    @DeleteMapping("/{organizationId}")
    fun deleteOrganization(
        @PathVariable organizationId: UUID,
    ): BaseApiResponse<Unit> {
        organizationService.delete(organizationId)
        return BaseApiResponse.success(Unit)
    }
}
