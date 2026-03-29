package com.olymp.platform.core.shipment.diameter.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import java.util.UUID

data class DiameterUpsertRequest(
    @field:NotNull
    @field:Min(1)
    val valueMm: Int,
    val active: Boolean = true,
)

data class DiameterResponse(
    val diameterId: UUID,
    val valueMm: Int,
    val active: Boolean,
)
