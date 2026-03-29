package com.olymp.platform.core.shipment.loading.dto

import com.olymp.platform.core.shipment.transport.domain.TransportCode
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import java.util.UUID

data class LoadingRuleUpsertRequest(
    @field:NotNull
    val pipeId: UUID,

    @field:NotNull
    val transportId: UUID,

    @field:NotNull
    @field:Min(1)
    val minUnits: Int,

    @field:NotNull
    @field:Min(1)
    val maxUnits: Int,

    val active: Boolean = true,
) {
    @get:jakarta.validation.constraints.AssertTrue(message = "minUnits не может быть больше maxUnits")
    val validRange: Boolean
        get() = minUnits <= maxUnits
}

data class LoadingRuleResponse(
    val loadingRuleId: UUID,
    val pipeId: UUID,
    val diameterValueMm: Int,
    val thicknessValueMm: Int,
    val transportId: UUID,
    val transportCode: TransportCode,
    val transportName: String,
    val minUnits: Int,
    val maxUnits: Int,
    val active: Boolean,
)
