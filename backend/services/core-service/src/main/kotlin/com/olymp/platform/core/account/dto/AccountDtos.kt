package com.olymp.platform.core.account.dto

import com.olymp.platform.starter.validation.annotation.AllowedValues
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.OffsetDateTime
import java.util.UUID

data class AccountUpsertRequest(
    @field:NotNull(message = "bankId обязателен")
    val bankId: UUID,
    val organizationId: UUID? = null,
    @field:NotBlank(message = "Номер счета обязателен")
    val accountNumber: String,
    @field:NotBlank(message = "Владелец счета обязателен")
    val ownerName: String,
    @field:AllowedValues(values = ["ACTIVE", "INACTIVE"], nullable = false, message = "Статус должен быть ACTIVE или INACTIVE")
    val status: String = "ACTIVE",
)

data class AccountResponse(
    val accountId: UUID,
    val bankId: UUID,
    val bankName: String,
    val organizationId: UUID?,
    val organizationName: String?,
    val accountNumber: String,
    val ownerName: String,
    val status: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)
