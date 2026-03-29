package com.olymp.platform.core.access.controller

import com.olymp.platform.core.access.application.AccessService
import com.olymp.platform.core.access.dto.MembershipResponse
import com.olymp.platform.core.access.dto.MembershipUpsertRequest
import com.olymp.platform.core.access.dto.PermissionResponse
import com.olymp.platform.core.access.dto.PermissionUpsertRequest
import com.olymp.platform.core.access.dto.RoleResponse
import com.olymp.platform.core.access.dto.RoleUpsertRequest
import com.olymp.platform.core.access.dto.UserResponse
import com.olymp.platform.core.access.dto.UserUpsertRequest
import com.olymp.platform.starter.web.api.BaseApiResponse
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import jakarta.validation.Valid
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@Validated
@RestController
@RequestMapping("/api/core")
class AccessController(
    private val accessService: AccessService,
) {

    @GetMapping("/users")
    fun listUsers(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<UserResponse>> = BaseApiResponse.success(
        accessService.listUsers(pageQuery),
    )

    @PostMapping("/users")
    fun createUser(
        @Valid @RequestBody request: UserUpsertRequest,
    ): BaseApiResponse<UserResponse> = BaseApiResponse.success(
        accessService.createUser(request),
    )

    @GetMapping("/users/{userId}")
    fun getUser(
        @PathVariable userId: UUID,
    ): BaseApiResponse<UserResponse> = BaseApiResponse.success(
        accessService.getUser(userId),
    )

    @PutMapping("/users/{userId}")
    fun updateUser(
        @PathVariable userId: UUID,
        @Valid @RequestBody request: UserUpsertRequest,
    ): BaseApiResponse<UserResponse> = BaseApiResponse.success(
        accessService.updateUser(userId, request),
    )

    @DeleteMapping("/users/{userId}")
    fun deleteUser(
        @PathVariable userId: UUID,
    ): BaseApiResponse<Unit> {
        accessService.deleteUser(userId)
        return BaseApiResponse.success(Unit)
    }

    @GetMapping("/roles")
    fun listRoles(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<RoleResponse>> = BaseApiResponse.success(
        accessService.listRoles(pageQuery),
    )

    @PostMapping("/roles")
    fun createRole(
        @Valid @RequestBody request: RoleUpsertRequest,
    ): BaseApiResponse<RoleResponse> = BaseApiResponse.success(
        accessService.createRole(request),
    )

    @GetMapping("/roles/{roleId}")
    fun getRole(
        @PathVariable roleId: UUID,
    ): BaseApiResponse<RoleResponse> = BaseApiResponse.success(
        accessService.getRole(roleId),
    )

    @PutMapping("/roles/{roleId}")
    fun updateRole(
        @PathVariable roleId: UUID,
        @Valid @RequestBody request: RoleUpsertRequest,
    ): BaseApiResponse<RoleResponse> = BaseApiResponse.success(
        accessService.updateRole(roleId, request),
    )

    @DeleteMapping("/roles/{roleId}")
    fun deleteRole(
        @PathVariable roleId: UUID,
    ): BaseApiResponse<Unit> {
        accessService.deleteRole(roleId)
        return BaseApiResponse.success(Unit)
    }

    @GetMapping("/permissions")
    fun listPermissions(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<PermissionResponse>> = BaseApiResponse.success(
        accessService.listPermissions(pageQuery),
    )

    @PostMapping("/permissions")
    fun createPermission(
        @Valid @RequestBody request: PermissionUpsertRequest,
    ): BaseApiResponse<PermissionResponse> = BaseApiResponse.success(
        accessService.createPermission(request),
    )

    @GetMapping("/permissions/{permissionId}")
    fun getPermission(
        @PathVariable permissionId: UUID,
    ): BaseApiResponse<PermissionResponse> = BaseApiResponse.success(
        accessService.getPermission(permissionId),
    )

    @PutMapping("/permissions/{permissionId}")
    fun updatePermission(
        @PathVariable permissionId: UUID,
        @Valid @RequestBody request: PermissionUpsertRequest,
    ): BaseApiResponse<PermissionResponse> = BaseApiResponse.success(
        accessService.updatePermission(permissionId, request),
    )

    @DeleteMapping("/permissions/{permissionId}")
    fun deletePermission(
        @PathVariable permissionId: UUID,
    ): BaseApiResponse<Unit> {
        accessService.deletePermission(permissionId)
        return BaseApiResponse.success(Unit)
    }

    @GetMapping("/memberships")
    fun listMemberships(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<MembershipResponse>> = BaseApiResponse.success(
        accessService.listMemberships(pageQuery),
    )

    @PostMapping("/memberships")
    fun createMembership(
        @Valid @RequestBody request: MembershipUpsertRequest,
    ): BaseApiResponse<MembershipResponse> = BaseApiResponse.success(
        accessService.createMembership(request),
    )

    @GetMapping("/memberships/{membershipId}")
    fun getMembership(
        @PathVariable membershipId: UUID,
    ): BaseApiResponse<MembershipResponse> = BaseApiResponse.success(
        accessService.getMembership(membershipId),
    )

    @PutMapping("/memberships/{membershipId}")
    fun updateMembership(
        @PathVariable membershipId: UUID,
        @Valid @RequestBody request: MembershipUpsertRequest,
    ): BaseApiResponse<MembershipResponse> = BaseApiResponse.success(
        accessService.updateMembership(membershipId, request),
    )

    @DeleteMapping("/memberships/{membershipId}")
    fun deleteMembership(
        @PathVariable membershipId: UUID,
    ): BaseApiResponse<Unit> {
        accessService.deleteMembership(membershipId)
        return BaseApiResponse.success(Unit)
    }
}
