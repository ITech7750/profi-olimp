package com.olymp.platform.core.access.application

import com.olymp.platform.core.access.domain.MembershipEntity
import com.olymp.platform.core.access.dto.MembershipResponse
import com.olymp.platform.core.access.dto.MembershipUpsertRequest
import com.olymp.platform.core.access.dto.PermissionResponse
import com.olymp.platform.core.access.dto.PermissionUpsertRequest
import com.olymp.platform.core.access.dto.RoleResponse
import com.olymp.platform.core.access.dto.RoleUpsertRequest
import com.olymp.platform.core.access.dto.UserResponse
import com.olymp.platform.core.access.dto.UserUpsertRequest
import com.olymp.platform.core.access.infrastructure.AppUserJpaRepository
import com.olymp.platform.core.access.infrastructure.MembershipJpaRepository
import com.olymp.platform.core.access.infrastructure.PermissionJpaRepository
import com.olymp.platform.core.access.infrastructure.RoleJpaRepository
import com.olymp.platform.core.location.domain.LocationEntity
import com.olymp.platform.core.location.infrastructure.LocationJpaRepository
import com.olymp.platform.core.organization.domain.OrganizationEntity
import com.olymp.platform.core.organization.infrastructure.OrganizationJpaRepository
import com.olymp.platform.starter.crudjpa.repository.deleteRequired
import com.olymp.platform.starter.crudjpa.repository.existsOrConflict
import com.olymp.platform.starter.crudjpa.repository.getRequired
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import com.olymp.platform.starter.web.paging.toPageResponse
import com.olymp.platform.starter.web.paging.toPageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class AccessService(
    private val appUserJpaRepository: AppUserJpaRepository,
    private val roleJpaRepository: RoleJpaRepository,
    private val permissionJpaRepository: PermissionJpaRepository,
    private val membershipJpaRepository: MembershipJpaRepository,
    private val organizationJpaRepository: OrganizationJpaRepository,
    private val locationJpaRepository: LocationJpaRepository,
    private val accessMapper: AccessMapper,
) {

    @Transactional
    fun createUser(request: UserUpsertRequest): UserResponse {
        val normalizedUsername = request.username.trim()
        existsOrConflict(
            exists = appUserJpaRepository.existsByUsernameIgnoreCase(normalizedUsername),
            message = "Пользователь с логином $normalizedUsername уже существует",
            details = mapOf("username" to normalizedUsername),
        )

        return accessMapper.toUserResponse(
            appUserJpaRepository.save(accessMapper.toNewUser(request)),
        )
    }

    @Transactional(readOnly = true)
    fun listUsers(pageQuery: PageQuery): PageResponse<UserResponse> = appUserJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(accessMapper::toUserResponse)

    @Transactional(readOnly = true)
    fun getUser(userId: UUID): UserResponse = accessMapper.toUserResponse(
        appUserJpaRepository.getRequired(userId, "User"),
    )

    @Transactional
    fun updateUser(
        userId: UUID,
        request: UserUpsertRequest,
    ): UserResponse {
        val current = appUserJpaRepository.getRequired(userId, "User")
        val normalizedUsername = request.username.trim()
        existsOrConflict(
            exists = appUserJpaRepository.existsByUsernameIgnoreCaseAndUserIdNot(normalizedUsername, userId),
            message = "Пользователь с логином $normalizedUsername уже существует",
            details = mapOf("username" to normalizedUsername),
        )

        return accessMapper.toUserResponse(
            appUserJpaRepository.save(accessMapper.applyUserUpdate(request, current)),
        )
    }

    @Transactional
    fun deleteUser(userId: UUID) {
        appUserJpaRepository.deleteRequired(userId, "User")
    }

    @Transactional
    fun createRole(request: RoleUpsertRequest): RoleResponse {
        val normalizedCode = request.code.trim().uppercase()
        existsOrConflict(
            exists = roleJpaRepository.existsByCodeIgnoreCase(normalizedCode),
            message = "Роль с кодом $normalizedCode уже существует",
            details = mapOf("code" to normalizedCode),
        )

        return accessMapper.toRoleResponse(
            roleJpaRepository.save(accessMapper.toNewRole(request)),
        )
    }

    @Transactional(readOnly = true)
    fun listRoles(pageQuery: PageQuery): PageResponse<RoleResponse> = roleJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(accessMapper::toRoleResponse)

    @Transactional(readOnly = true)
    fun getRole(roleId: UUID): RoleResponse = accessMapper.toRoleResponse(
        roleJpaRepository.getRequired(roleId, "Role"),
    )

    @Transactional
    fun updateRole(
        roleId: UUID,
        request: RoleUpsertRequest,
    ): RoleResponse {
        val current = roleJpaRepository.getRequired(roleId, "Role")
        val normalizedCode = request.code.trim().uppercase()
        existsOrConflict(
            exists = roleJpaRepository.existsByCodeIgnoreCaseAndRoleIdNot(normalizedCode, roleId),
            message = "Роль с кодом $normalizedCode уже существует",
            details = mapOf("code" to normalizedCode),
        )

        return accessMapper.toRoleResponse(
            roleJpaRepository.save(accessMapper.applyRoleUpdate(request, current)),
        )
    }

    @Transactional
    fun deleteRole(roleId: UUID) {
        roleJpaRepository.deleteRequired(roleId, "Role")
    }

    @Transactional
    fun createPermission(request: PermissionUpsertRequest): PermissionResponse {
        val normalizedCode = request.code.trim().uppercase()
        existsOrConflict(
            exists = permissionJpaRepository.existsByCodeIgnoreCase(normalizedCode),
            message = "Разрешение с кодом $normalizedCode уже существует",
            details = mapOf("code" to normalizedCode),
        )

        return accessMapper.toPermissionResponse(
            permissionJpaRepository.save(accessMapper.toNewPermission(request)),
        )
    }

    @Transactional(readOnly = true)
    fun listPermissions(pageQuery: PageQuery): PageResponse<PermissionResponse> = permissionJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(accessMapper::toPermissionResponse)

    @Transactional(readOnly = true)
    fun getPermission(permissionId: UUID): PermissionResponse = accessMapper.toPermissionResponse(
        permissionJpaRepository.getRequired(permissionId, "Permission"),
    )

    @Transactional
    fun updatePermission(
        permissionId: UUID,
        request: PermissionUpsertRequest,
    ): PermissionResponse {
        val current = permissionJpaRepository.getRequired(permissionId, "Permission")
        val normalizedCode = request.code.trim().uppercase()
        existsOrConflict(
            exists = permissionJpaRepository.existsByCodeIgnoreCaseAndPermissionIdNot(normalizedCode, permissionId),
            message = "Разрешение с кодом $normalizedCode уже существует",
            details = mapOf("code" to normalizedCode),
        )

        return accessMapper.toPermissionResponse(
            permissionJpaRepository.save(accessMapper.applyPermissionUpdate(request, current)),
        )
    }

    @Transactional
    fun deletePermission(permissionId: UUID) {
        permissionJpaRepository.deleteRequired(permissionId, "Permission")
    }

    @Transactional
    fun createMembership(request: MembershipUpsertRequest): MembershipResponse {
        val membership = MembershipEntity(
            user = appUserJpaRepository.getRequired(request.userId, "User"),
            role = roleJpaRepository.getRequired(request.roleId, "Role"),
            organization = resolveOrganization(request.organizationId),
            location = resolveLocation(request.locationId),
            permissions = resolvePermissions(request.permissionIds),
            status = request.status.trim().uppercase(),
        )

        return accessMapper.toMembershipResponse(
            membershipJpaRepository.save(membership),
        )
    }

    @Transactional(readOnly = true)
    fun listMemberships(pageQuery: PageQuery): PageResponse<MembershipResponse> = membershipJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(accessMapper::toMembershipResponse)

    @Transactional(readOnly = true)
    fun getMembership(membershipId: UUID): MembershipResponse = accessMapper.toMembershipResponse(
        membershipJpaRepository.findDetailedByMembershipId(membershipId)
            .orElseThrow { com.olymp.platform.starter.web.error.NotFoundException("Membership $membershipId was not found") },
    )

    @Transactional
    fun updateMembership(
        membershipId: UUID,
        request: MembershipUpsertRequest,
    ): MembershipResponse {
        val current = membershipJpaRepository.findDetailedByMembershipId(membershipId)
            .orElseThrow { com.olymp.platform.starter.web.error.NotFoundException("Membership $membershipId was not found") }

        current.user = appUserJpaRepository.getRequired(request.userId, "User")
        current.role = roleJpaRepository.getRequired(request.roleId, "Role")
        current.organization = resolveOrganization(request.organizationId)
        current.location = resolveLocation(request.locationId)
        current.permissions = resolvePermissions(request.permissionIds)
        current.status = request.status.trim().uppercase()

        return accessMapper.toMembershipResponse(
            membershipJpaRepository.save(current),
        )
    }

    @Transactional
    fun deleteMembership(membershipId: UUID) {
        membershipJpaRepository.deleteRequired(membershipId, "Membership")
    }

    private fun resolveOrganization(organizationId: UUID?): OrganizationEntity? = organizationId
        ?.let { organizationJpaRepository.getRequired(it, "Organization") }

    private fun resolveLocation(locationId: UUID?): LocationEntity? = locationId
        ?.let { locationJpaRepository.getRequired(it, "Location") }

    private fun resolvePermissions(permissionIds: Set<UUID>): MutableSet<com.olymp.platform.core.access.domain.PermissionEntity> = permissionIds
        .map { permissionJpaRepository.getRequired(it, "Permission") }
        .toMutableSet()
}
