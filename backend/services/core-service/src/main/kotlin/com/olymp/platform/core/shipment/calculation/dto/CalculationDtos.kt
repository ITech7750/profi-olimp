package com.olymp.platform.core.shipment.calculation.dto

import com.olymp.platform.core.shipment.transport.domain.TransportCode
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import java.time.Instant
import java.util.UUID

data class CalculationCreateRequest(
    @field:NotNull
    val pipeId: UUID,

    @field:NotNull
    @field:Min(1)
    val requestedQuantity: Int,

    val preferredTransportId: UUID? = null,
)

data class CalculationOptionResponse(
    val optionId: UUID,
    val transportId: UUID,
    val transportCode: TransportCode,
    val transportName: String,
    val requiredUnits: Int,
    val capacityPerUnit: Int,
    val totalCapacity: Int,
    val spareCapacity: Int,
    val lastUnitLoad: Int,
)

data class CalculationSummaryResponse(
    val calculationId: UUID,
    val pipeId: UUID,
    val diameterValueMm: Int,
    val thicknessValueMm: Int,
    val requestedQuantity: Int,
    val preferredTransportId: UUID?,
    val preferredTransportCode: TransportCode?,
    val bestTransportName: String?,
    val bestRequiredUnits: Int?,
    val createdAt: Instant,
)

data class CalculationResponse(
    val calculationId: UUID,
    val pipeId: UUID,
    val diameterValueMm: Int,
    val thicknessValueMm: Int,
    val requestedQuantity: Int,
    val preferredTransportId: UUID?,
    val preferredTransportCode: TransportCode?,
    val status: String,
    val createdAt: Instant,
    val options: List<CalculationOptionResponse>,
)
