package com.olymp.platform.core.shipment.pipe.controller

import com.olymp.platform.core.shipment.pipe.application.PipeService
import com.olymp.platform.core.shipment.pipe.dto.PipeResponse
import com.olymp.platform.core.shipment.pipe.dto.PipeUpsertRequest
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
@RequestMapping("/api/shipment/pipes")
class PipeController(
    private val pipeService: PipeService,
) {

    @GetMapping
    fun list(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<PipeResponse>> = BaseApiResponse.success(
        pipeService.list(pageQuery),
    )

    @GetMapping("/{pipeId}")
    fun get(
        @PathVariable pipeId: UUID,
    ): BaseApiResponse<PipeResponse> = BaseApiResponse.success(
        pipeService.get(pipeId),
    )

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    fun create(
        @Valid @RequestBody request: PipeUpsertRequest,
    ): BaseApiResponse<PipeResponse> = BaseApiResponse.success(
        pipeService.create(request),
    )

    @PutMapping("/{pipeId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(
        @PathVariable pipeId: UUID,
        @Valid @RequestBody request: PipeUpsertRequest,
    ): BaseApiResponse<PipeResponse> = BaseApiResponse.success(
        pipeService.update(pipeId, request),
    )

    @DeleteMapping("/{pipeId}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(
        @PathVariable pipeId: UUID,
    ): BaseApiResponse<Unit> {
        pipeService.delete(pipeId)
        return BaseApiResponse.success(Unit)
    }
}
