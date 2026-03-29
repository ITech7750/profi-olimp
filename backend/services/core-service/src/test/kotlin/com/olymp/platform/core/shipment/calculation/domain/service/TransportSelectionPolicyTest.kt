package com.olymp.platform.core.shipment.calculation.domain.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.util.UUID

class TransportSelectionPolicyTest {

    private val policy = TransportSelectionPolicy()

    @Test
    fun `buildOptions should prefer transport with fewer units`() {
        val options = policy.buildOptions(
            requestedQuantity = 73,
            candidates = listOf(
                LoadingCandidate(
                    transportId = UUID.fromString("30000000-0000-0000-0000-000000000002"),
                    transportName = "ЖД вагон",
                    capacityPerUnit = 40,
                ),
                LoadingCandidate(
                    transportId = UUID.fromString("30000000-0000-0000-0000-000000000001"),
                    transportName = "Автотранспорт",
                    capacityPerUnit = 19,
                ),
            ),
        )

        assertEquals(2, options.first().requiredUnits)
        assertEquals(40, options.first().capacityPerUnit)
        assertEquals(7, options.first().spareCapacity)
        assertEquals(33, options.first().lastUnitLoad)
    }
}
