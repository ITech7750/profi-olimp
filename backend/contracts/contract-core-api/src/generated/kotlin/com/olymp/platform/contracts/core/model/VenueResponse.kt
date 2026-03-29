package com.olymp.platform.contracts.core.model

import java.util.UUID

data class VenueResponse(
    val venueId: UUID,
    val name: String,
    val city: String,
    val capacity: Int,
    val seats: List<SeatResponse>,
)

