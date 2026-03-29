package com.olymp.platform.core.organization.domain

import com.olymp.platform.starter.db.entity.BaseActorAuditEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "organization_unit")
class OrganizationEntity(
    @Id
    @Column(name = "organization_id", nullable = false)
    var organizationId: UUID = UUID.randomUUID(),
    @Column(name = "name", nullable = false)
    var name: String = "",
    @Column(name = "short_name")
    var shortName: String? = null,
    @Column(name = "status", nullable = false)
    var status: String = "ACTIVE",
) : BaseActorAuditEntity()
