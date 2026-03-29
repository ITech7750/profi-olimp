package com.olymp.platform.core.shipment.transport.controller

import com.olymp.platform.core.shipment.transport.application.TransportService
import com.olymp.platform.core.shipment.transport.dto.TransportResponse
import com.olymp.platform.core.shipment.transport.dto.TransportUpsertRequest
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
@RequestMapping("/api/shipment/transports")
class TransportController(
    private val transportService: TransportService,
) {

    @GetMapping
    fun list(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<TransportResponse>> = BaseApiResponse.success(
        transportService.list(pageQuery),
    )

    @GetMapping("/{transportId}")
    fun get(
        @PathVariable transportId: UUID,
    ): BaseApiResponse<TransportResponse> = BaseApiResponse.success(
        transportService.get(transportId),
    )

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    fun create(
        @Valid @RequestBody request: TransportUpsertRequest,
    ): BaseApiResponse<TransportResponse> = BaseApiResponse.success(
        transportService.create(request),
    )

    @PutMapping("/{transportId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(
        @PathVariable transportId: UUID,
        @Valid @RequestBody request: TransportUpsertRequest,
    ): BaseApiResponse<TransportResponse> = BaseApiResponse.success(
        transportService.update(transportId, request),
    )

    @DeleteMapping("/{transportId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(
        @PathVariable transportId: UUID,
    ): BaseApiResponse<Unit> {
        transportService.delete(transportId)
        return BaseApiResponse.success(Unit)
    }
}
