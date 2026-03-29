package com.olymp.platform.contracts.core.model

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.OffsetDateTime

data class EventUpdateRequest(
    @field:NotBlank
    val title: String,
    @field:NotNull
    val startsAt: OffsetDateTime,
    @field:NotNull
    val endsAt: OffsetDateTime,
    @field:NotBlank
    val status: String,
)

