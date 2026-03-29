package com.olymp.platform.core.shipment.calculation.application

import com.olymp.platform.core.shipment.calculation.domain.CalculationEntity
import com.olymp.platform.core.shipment.calculation.domain.CalculationOptionEntity
import com.olymp.platform.core.shipment.calculation.dto.CalculationOptionResponse
import com.olymp.platform.core.shipment.calculation.dto.CalculationResponse
import com.olymp.platform.core.shipment.calculation.dto.CalculationSummaryResponse
import org.springframework.stereotype.Component

@Component
class CalculationMapper {

    fun toResponse(entity: CalculationEntity): CalculationResponse = CalculationResponse(
        calculationId = entity.calculationId,
        pipeId = entity.pipeSpec.pipeId,
        diameterValueMm = entity.pipeSpec.diameter.valueMm,
        thicknessValueMm = entity.pipeSpec.thickness.valueMm,
        requestedQuantity = entity.requestedQuantity,
        preferredTransportId = entity.preferredTransport?.transportId,
        preferredTransportCode = entity.preferredTransport?.code,
        status = entity.status,
        createdAt = entity.createdAt,
        options = entity.options.map(::toOptionResponse),
    )

    fun toSummaryResponse(entity: CalculationEntity): CalculationSummaryResponse = CalculationSummaryResponse(
        calculationId = entity.calculationId,
        pipeId = entity.pipeSpec.pipeId,
        diameterValueMm = entity.pipeSpec.diameter.valueMm,
        thicknessValueMm = entity.pipeSpec.thickness.valueMm,
        requestedQuantity = entity.requestedQuantity,
        preferredTransportId = entity.preferredTransport?.transportId,
        preferredTransportCode = entity.preferredTransport?.code,
        bestTransportName = entity.options.firstOrNull()?.transport?.name,
        bestRequiredUnits = entity.options.firstOrNull()?.requiredUnits,
        createdAt = entity.createdAt,
    )

    private fun toOptionResponse(entity: CalculationOptionEntity): CalculationOptionResponse = CalculationOptionResponse(
        optionId = entity.optionId,
        transportId = entity.transport.transportId,
        transportCode = entity.transport.code,
        transportName = entity.transport.name,
        requiredUnits = entity.requiredUnits,
        capacityPerUnit = entity.capacityPerUnit,
        totalCapacity = entity.totalCapacity,
        spareCapacity = entity.spareCapacity,
        lastUnitLoad = entity.lastUnitLoad,
    )
}
