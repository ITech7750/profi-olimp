package com.olymp.platform.starter.validation.example

import com.olymp.platform.starter.validation.annotation.AllowedValues
import com.olymp.platform.starter.validation.annotation.DateRange
import com.olymp.platform.starter.validation.annotation.NullOrNotBlank
import java.time.OffsetDateTime

@DateRange(
    startField = "startsAt",
    endField = "endsAt",
    message = "Дата окончания должна быть позже даты начала",
)
data class EventCreateRequestExample(
    @field:NullOrNotBlank
    val title: String?,
    @field:AllowedValues(values = ["PLANNED", "ACTIVE", "CANCELLED"], nullable = false)
    val status: String,
    val startsAt: OffsetDateTime,
    val endsAt: OffsetDateTime,
)
