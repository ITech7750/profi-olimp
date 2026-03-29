package com.olymp.platform.core.access.domain

import com.olymp.platform.core.location.domain.LocationEntity
import com.olymp.platform.core.organization.domain.OrganizationEntity
import com.olymp.platform.starter.db.entity.BaseActorAuditEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "access_membership")
class MembershipEntity(
    @Id
    @Column(name = "membership_id", nullable = false)
    var membershipId: UUID = UUID.randomUUID(),
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: AppUserEntity? = null,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    var role: RoleEntity? = null,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    var organization: OrganizationEntity? = null,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    var location: LocationEntity? = null,
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "access_membership_permission",
        joinColumns = [JoinColumn(name = "membership_id")],
        inverseJoinColumns = [JoinColumn(name = "permission_id")],
    )
    var permissions: MutableSet<PermissionEntity> = linkedSetOf(),
    @Column(name = "status", nullable = false)
    var status: String = "ACTIVE",
) : BaseActorAuditEntity()
