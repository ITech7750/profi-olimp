package com.olymp.platform.contracts.core.model

import java.util.UUID

data class SeatResponse(
    val seatId: UUID,
    val code: String,
    val zone: String,
)

