package com.olymp.platform.core.access.dto

import com.olymp.platform.starter.validation.annotation.AllowedValues
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.OffsetDateTime
import java.util.UUID

data class UserUpsertRequest(
    @field:NotBlank(message = "Логин обязателен")
    val username: String,
    @field:NotBlank(message = "ФИО обязательно")
    val fullName: String,
    @field:Email(message = "Email должен быть корректным")
    @field:NotBlank(message = "Email обязателен")
    val email: String,
    @field:AllowedValues(values = ["ACTIVE", "INACTIVE"], nullable = false, message = "Статус должен быть ACTIVE или INACTIVE")
    val status: String = "ACTIVE",
)

data class UserResponse(
    val userId: UUID,
    val username: String,
    val fullName: String,
    val email: String,
    val status: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)

data class RoleUpsertRequest(
    @field:NotBlank(message = "Код роли обязателен")
    val code: String,
    @field:NotBlank(message = "Название роли обязательно")
    val name: String,
    @field:AllowedValues(values = ["ACTIVE", "INACTIVE"], nullable = false, message = "Статус должен быть ACTIVE или INACTIVE")
    val status: String = "ACTIVE",
)

data class RoleResponse(
    val roleId: UUID,
    val code: String,
    val name: String,
    val status: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)

data class PermissionUpsertRequest(
    @field:NotBlank(message = "Код разрешения обязателен")
    val code: String,
    @field:NotBlank(message = "Название разрешения обязательно")
    val name: String,
    @field:AllowedValues(values = ["ACTIVE", "INACTIVE"], nullable = false, message = "Статус должен быть ACTIVE или INACTIVE")
    val status: String = "ACTIVE",
)

data class PermissionResponse(
    val permissionId: UUID,
    val code: String,
    val name: String,
    val status: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)

data class MembershipUpsertRequest(
    @field:NotNull(message = "userId обязателен")
    val userId: UUID,
    @field:NotNull(message = "roleId обязателен")
    val roleId: UUID,
    val organizationId: UUID? = null,
    val locationId: UUID? = null,
    val permissionIds: Set<UUID> = emptySet(),
    @field:AllowedValues(values = ["ACTIVE", "INACTIVE"], nullable = false, message = "Статус должен быть ACTIVE или INACTIVE")
    val status: String = "ACTIVE",
)

data class MembershipResponse(
    val membershipId: UUID,
    val userId: UUID,
    val username: String,
    val roleId: UUID,
    val roleCode: String,
    val organizationId: UUID?,
    val organizationName: String?,
    val locationId: UUID?,
    val locationName: String?,
    val permissionIds: Set<UUID>,
    val permissionCodes: Set<String>,
    val status: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)
