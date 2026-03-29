package com.olymp.platform.core.shipment.transport.dto

import com.olymp.platform.core.shipment.transport.domain.TransportCode
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal
import java.util.UUID

data class TransportUpsertRequest(
    @field:NotNull
    val code: TransportCode,

    @field:NotBlank
    val name: String,

    @field:NotNull
    @field:DecimalMin("0.001")
    val payloadTons: BigDecimal,

    @field:NotNull
    @field:DecimalMin("0.001")
    val innerWidthMeters: BigDecimal,

    @field:NotNull
    @field:DecimalMin("0.001")
    val innerHeightMeters: BigDecimal,

    @field:NotNull
    @field:DecimalMin("0.001")
    val innerLengthMeters: BigDecimal,

    val active: Boolean = true,
)

data class TransportResponse(
    val transportId: UUID,
    val code: TransportCode,
    val name: String,
    val payloadTons: BigDecimal,
    val innerWidthMeters: BigDecimal,
    val innerHeightMeters: BigDecimal,
    val innerLengthMeters: BigDecimal,
    val active: Boolean,
)
