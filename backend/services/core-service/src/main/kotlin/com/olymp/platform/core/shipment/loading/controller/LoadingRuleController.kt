package com.olymp.platform.core.shipment.loading.controller

import com.olymp.platform.core.shipment.loading.application.LoadingRuleService
import com.olymp.platform.core.shipment.loading.dto.LoadingRuleResponse
import com.olymp.platform.core.shipment.loading.dto.LoadingRuleUpsertRequest
import com.olymp.platform.starter.web.api.BaseApiResponse
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import jakarta.validation.Valid
import org.springframework.security.access.prepost.PreAuthorize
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
@RequestMapping("/api/shipment/loading-rules")
class LoadingRuleController(
    private val loadingRuleService: LoadingRuleService,
) {

    @GetMapping
    fun list(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<LoadingRuleResponse>> = BaseApiResponse.success(
        loadingRuleService.list(pageQuery),
    )

    @GetMapping("/{loadingRuleId}")
    fun get(
        @PathVariable loadingRuleId: UUID,
    ): BaseApiResponse<LoadingRuleResponse> = BaseApiResponse.success(
        loadingRuleService.get(loadingRuleId),
    )

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    fun create(
        @Valid @RequestBody request: LoadingRuleUpsertRequest,
    ): BaseApiResponse<LoadingRuleResponse> = BaseApiResponse.success(
        loadingRuleService.create(request),
    )

    @PutMapping("/{loadingRuleId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(
        @PathVariable loadingRuleId: UUID,
        @Valid @RequestBody request: LoadingRuleUpsertRequest,
    ): BaseApiResponse<LoadingRuleResponse> = BaseApiResponse.success(
        loadingRuleService.update(loadingRuleId, request),
    )

    @DeleteMapping("/{loadingRuleId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(
        @PathVariable loadingRuleId: UUID,
    ): BaseApiResponse<Unit> {
        loadingRuleService.delete(loadingRuleId)
        return BaseApiResponse.success(Unit)
    }
}
