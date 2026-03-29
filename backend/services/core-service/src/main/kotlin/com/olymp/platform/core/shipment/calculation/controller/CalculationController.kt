package com.olymp.platform.core.shipment.calculation.controller

import com.olymp.platform.core.shipment.calculation.application.CalculationService
import com.olymp.platform.core.shipment.calculation.dto.CalculationCreateRequest
import com.olymp.platform.core.shipment.calculation.dto.CalculationResponse
import com.olymp.platform.core.shipment.calculation.dto.CalculationSummaryResponse
import com.olymp.platform.starter.web.api.BaseApiResponse
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import jakarta.validation.Valid
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@Validated
@RestController
@RequestMapping("/api/shipment/calculations")
class CalculationController(
    private val calculationService: CalculationService,
) {

    @GetMapping
    fun list(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<CalculationSummaryResponse>> = BaseApiResponse.success(
        calculationService.list(pageQuery),
    )

    @GetMapping("/{calculationId}")
    fun get(
        @PathVariable calculationId: UUID,
    ): BaseApiResponse<CalculationResponse> = BaseApiResponse.success(
        calculationService.get(calculationId),
    )

    @PostMapping
    fun create(
        @Valid @RequestBody request: CalculationCreateRequest,
    ): BaseApiResponse<CalculationResponse> = BaseApiResponse.success(
        calculationService.create(request),
    )
}
