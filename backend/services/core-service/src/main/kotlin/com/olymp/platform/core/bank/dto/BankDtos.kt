package com.olymp.platform.core.bank.dto

import com.olymp.platform.starter.validation.annotation.AllowedValues
import jakarta.validation.constraints.NotBlank
import java.time.OffsetDateTime
import java.util.UUID

data class BankUpsertRequest(
    @field:NotBlank(message = "Название банка обязательно")
    val name: String,
    @field:NotBlank(message = "Код банка обязателен")
    val code: String,
    @field:AllowedValues(values = ["ACTIVE", "INACTIVE"], nullable = false, message = "Статус должен быть ACTIVE или INACTIVE")
    val status: String = "ACTIVE",
)

data class BankResponse(
    val bankId: UUID,
    val name: String,
    val code: String,
    val status: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)
