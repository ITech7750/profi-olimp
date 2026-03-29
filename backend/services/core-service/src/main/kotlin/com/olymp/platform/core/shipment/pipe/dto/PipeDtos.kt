package com.olymp.platform.core.shipment.pipe.dto

import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal
import java.util.UUID

data class PipeUpsertRequest(
    @field:NotNull
    val diameterId: UUID,

    @field:NotNull
    val thicknessId: UUID,

    @field:NotNull
    @field:DecimalMin("0.001")
    val weightMinTons: BigDecimal,

    @field:NotNull
    @field:DecimalMin("0.001")
    val weightMaxTons: BigDecimal,

    @field:NotNull
    @field:DecimalMin("0.001")
    val lengthMeters: BigDecimal,

    val active: Boolean = true,
) {
    @get:jakarta.validation.constraints.AssertTrue(message = "weightMinTons не может быть больше weightMaxTons")
    val validWeightRange: Boolean
        get() = weightMinTons <= weightMaxTons
}

data class PipeResponse(
    val pipeId: UUID,
    val diameterId: UUID,
    val diameterValueMm: Int,
    val thicknessId: UUID,
    val thicknessValueMm: Int,
    val weightMinTons: BigDecimal,
    val weightMaxTons: BigDecimal,
    val lengthMeters: BigDecimal,
    val active: Boolean,
)
