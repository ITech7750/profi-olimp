package com.olymp.platform.core.shipment.thickness.controller

import com.olymp.platform.core.shipment.thickness.application.ThicknessService
import com.olymp.platform.core.shipment.thickness.dto.ThicknessResponse
import com.olymp.platform.core.shipment.thickness.dto.ThicknessUpsertRequest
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
@RequestMapping("/api/shipment/thicknesses")
class ThicknessController(
    private val thicknessService: ThicknessService,
) {

    @GetMapping
    fun list(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<ThicknessResponse>> = BaseApiResponse.success(
        thicknessService.list(pageQuery),
    )

    @GetMapping("/{thicknessId}")
    fun get(
        @PathVariable thicknessId: UUID,
    ): BaseApiResponse<ThicknessResponse> = BaseApiResponse.success(
        thicknessService.get(thicknessId),
    )

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    fun create(
        @Valid @RequestBody request: ThicknessUpsertRequest,
    ): BaseApiResponse<ThicknessResponse> = BaseApiResponse.success(
        thicknessService.create(request),
    )

    @PutMapping("/{thicknessId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(
        @PathVariable thicknessId: UUID,
        @Valid @RequestBody request: ThicknessUpsertRequest,
    ): BaseApiResponse<ThicknessResponse> = BaseApiResponse.success(
        thicknessService.update(thicknessId, request),
    )

    @DeleteMapping("/{thicknessId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(
        @PathVariable thicknessId: UUID,
    ): BaseApiResponse<Unit> {
        thicknessService.delete(thicknessId)
        return BaseApiResponse.success(Unit)
    }
}
