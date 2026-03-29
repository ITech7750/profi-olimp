package com.olymp.platform.core.access.application

import com.olymp.platform.core.access.domain.AppUserEntity
import com.olymp.platform.core.access.domain.MembershipEntity
import com.olymp.platform.core.access.domain.PermissionEntity
import com.olymp.platform.core.access.domain.RoleEntity
import com.olymp.platform.core.access.dto.MembershipResponse
import com.olymp.platform.core.access.dto.PermissionResponse
import com.olymp.platform.core.access.dto.PermissionUpsertRequest
import com.olymp.platform.core.access.dto.RoleResponse
import com.olymp.platform.core.access.dto.RoleUpsertRequest
import com.olymp.platform.core.access.dto.UserResponse
import com.olymp.platform.core.access.dto.UserUpsertRequest
import org.springframework.stereotype.Component

@Component
class AccessMapper {

    fun toNewUser(request: UserUpsertRequest): AppUserEntity = AppUserEntity(
        username = request.username.trim(),
        fullName = request.fullName.trim(),
        email = request.email.trim().lowercase(),
        status = request.status.trim().uppercase(),
    )

    fun applyUserUpdate(
        request: UserUpsertRequest,
        target: AppUserEntity,
    ): AppUserEntity {
        target.username = request.username.trim()
        target.fullName = request.fullName.trim()
        target.email = request.email.trim().lowercase()
        target.status = request.status.trim().uppercase()
        return target
    }

    fun toUserResponse(entity: AppUserEntity): UserResponse = UserResponse(
        userId = entity.userId,
        username = entity.username,
        fullName = entity.fullName,
        email = entity.email,
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt,
    )

    fun toNewRole(request: RoleUpsertRequest): RoleEntity = RoleEntity(
        code = request.code.trim().uppercase(),
        name = request.name.trim(),
        status = request.status.trim().uppercase(),
    )

    fun applyRoleUpdate(
        request: RoleUpsertRequest,
        target: RoleEntity,
    ): RoleEntity {
        target.code = request.code.trim().uppercase()
        target.name = request.name.trim()
        target.status = request.status.trim().uppercase()
        return target
    }

    fun toRoleResponse(entity: RoleEntity): RoleResponse = RoleResponse(
        roleId = entity.roleId,
        code = entity.code,
        name = entity.name,
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt,
    )

    fun toNewPermission(request: PermissionUpsertRequest): PermissionEntity = PermissionEntity(
        code = request.code.trim().uppercase(),
        name = request.name.trim(),
        status = request.status.trim().uppercase(),
    )

    fun applyPermissionUpdate(
        request: PermissionUpsertRequest,
        target: PermissionEntity,
    ): PermissionEntity {
        target.code = request.code.trim().uppercase()
        target.name = request.name.trim()
        target.status = request.status.trim().uppercase()
        return target
    }

    fun toPermissionResponse(entity: PermissionEntity): PermissionResponse = PermissionResponse(
        permissionId = entity.permissionId,
        code = entity.code,
        name = entity.name,
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt,
    )

    fun toMembershipResponse(entity: MembershipEntity): MembershipResponse = MembershipResponse(
        membershipId = entity.membershipId,
        userId = requireNotNull(entity.user).userId,
        username = requireNotNull(entity.user).username,
        roleId = requireNotNull(entity.role).roleId,
        roleCode = requireNotNull(entity.role).code,
        organizationId = entity.organization?.organizationId,
        organizationName = entity.organization?.name,
        locationId = entity.location?.locationId,
        locationName = entity.location?.name,
        permissionIds = entity.permissions.map { it.permissionId }.toSet(),
        permissionCodes = entity.permissions.map { it.code }.toSet(),
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt,
    )
}
