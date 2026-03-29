package com.olymp.platform.core.organization.dto

import com.olymp.platform.starter.validation.annotation.AllowedValues
import com.olymp.platform.starter.validation.annotation.NullOrNotBlank
import jakarta.validation.constraints.NotBlank
import java.time.OffsetDateTime
import java.util.UUID

data class OrganizationUpsertRequest(
    @field:NotBlank(message = "Название организации обязательно")
    val name: String,
    @field:NullOrNotBlank
    val shortName: String? = null,
    @field:AllowedValues(values = ["ACTIVE", "INACTIVE"], nullable = false, message = "Статус должен быть ACTIVE или INACTIVE")
    val status: String = "ACTIVE",
)

data class OrganizationResponse(
    val organizationId: UUID,
    val name: String,
    val shortName: String?,
    val status: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)
