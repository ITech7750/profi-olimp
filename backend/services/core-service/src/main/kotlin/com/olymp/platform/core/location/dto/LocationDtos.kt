package com.olymp.platform.core.location.dto

import com.olymp.platform.starter.validation.annotation.AllowedValues
import jakarta.validation.constraints.NotBlank
import java.time.OffsetDateTime
import java.util.UUID

data class LocationUpsertRequest(
    val organizationId: UUID? = null,
    @field:NotBlank(message = "Название локации обязательно")
    val name: String,
    @field:NotBlank(message = "Город обязателен")
    val city: String,
    @field:NotBlank(message = "Адрес обязателен")
    val address: String,
    @field:AllowedValues(values = ["ACTIVE", "INACTIVE"], nullable = false, message = "Статус должен быть ACTIVE или INACTIVE")
    val status: String = "ACTIVE",
)

data class LocationResponse(
    val locationId: UUID,
    val organizationId: UUID?,
    val organizationName: String?,
    val name: String,
    val city: String,
    val address: String,
    val status: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)
