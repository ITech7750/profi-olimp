package com.olymp.platform.core.shipment.diameter.controller

import com.olymp.platform.core.shipment.diameter.application.DiameterService
import com.olymp.platform.core.shipment.diameter.dto.DiameterResponse
import com.olymp.platform.core.shipment.diameter.dto.DiameterUpsertRequest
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
@RequestMapping("/api/shipment/diameters")
class DiameterController(
    private val diameterService: DiameterService,
) {

    @GetMapping
    fun list(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<DiameterResponse>> = BaseApiResponse.success(
        diameterService.list(pageQuery),
    )

    @GetMapping("/{diameterId}")
    fun get(
        @PathVariable diameterId: UUID,
    ): BaseApiResponse<DiameterResponse> = BaseApiResponse.success(
        diameterService.get(diameterId),
    )

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    fun create(
        @Valid @RequestBody request: DiameterUpsertRequest,
    ): BaseApiResponse<DiameterResponse> = BaseApiResponse.success(
        diameterService.create(request),
    )

    @PutMapping("/{diameterId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(
        @PathVariable diameterId: UUID,
        @Valid @RequestBody request: DiameterUpsertRequest,
    ): BaseApiResponse<DiameterResponse> = BaseApiResponse.success(
        diameterService.update(diameterId, request),
    )

    @DeleteMapping("/{diameterId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(
        @PathVariable diameterId: UUID,
    ): BaseApiResponse<Unit> {
        diameterService.delete(diameterId)
        return BaseApiResponse.success(Unit)
    }
}
