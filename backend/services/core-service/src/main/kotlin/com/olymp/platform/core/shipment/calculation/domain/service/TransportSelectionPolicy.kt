package com.olymp.platform.core.shipment.calculation.domain.service

import org.springframework.stereotype.Component
import java.util.UUID
import kotlin.math.ceil

data class LoadingCandidate(
    val transportId: UUID,
    val transportName: String,
    val capacityPerUnit: Int,
)

data class CalculatedOption(
    val transportId: UUID,
    val requiredUnits: Int,
    val capacityPerUnit: Int,
    val totalCapacity: Int,
    val spareCapacity: Int,
    val lastUnitLoad: Int,
)

/**
 * Класс,которыйй ычисляет минимальное количество транспортных единиц
 * по верхней границе нормы загрузки для каждого вида транспорта.
 */
@Component
class TransportSelectionPolicy {

    fun buildOptions(
        requestedQuantity: Int,
        candidates: List<LoadingCandidate>,
    ): List<CalculatedOption> = candidates
        .map { candidate ->
            val requiredUnits = ceil(requestedQuantity.toDouble() / candidate.capacityPerUnit.toDouble()).toInt()
            val totalCapacity = requiredUnits * candidate.capacityPerUnit
            val spareCapacity = totalCapacity - requestedQuantity
            val lastUnitLoad = requestedQuantity - ((requiredUnits - 1) * candidate.capacityPerUnit)
            CalculatedOption(
                transportId = candidate.transportId,
                requiredUnits = requiredUnits,
                capacityPerUnit = candidate.capacityPerUnit,
                totalCapacity = totalCapacity,
                spareCapacity = spareCapacity,
                lastUnitLoad = lastUnitLoad,
            )
        }
        .sortedWith(compareBy<CalculatedOption> { it.requiredUnits }.thenBy { it.spareCapacity })
}
