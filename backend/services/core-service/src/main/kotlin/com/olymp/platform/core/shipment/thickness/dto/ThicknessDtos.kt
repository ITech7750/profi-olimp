package com.olymp.platform.core.shipment.thickness.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import java.util.UUID

data class ThicknessUpsertRequest(
    @field:NotNull
    @field:Min(1)
    val valueMm: Int,
    val active: Boolean = true,
)

data class ThicknessResponse(
    val thicknessId: UUID,
    val valueMm: Int,
    val active: Boolean,
)
