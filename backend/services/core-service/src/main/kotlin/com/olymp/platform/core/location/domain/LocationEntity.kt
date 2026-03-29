package com.olymp.platform.core.location.domain

import com.olymp.platform.core.organization.domain.OrganizationEntity
import com.olymp.platform.starter.db.entity.BaseActorAuditEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "location_point")
class LocationEntity(
    @Id
    @Column(name = "location_id", nullable = false)
    var locationId: UUID = UUID.randomUUID(),
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    var organization: OrganizationEntity? = null,
    @Column(name = "name", nullable = false)
    var name: String = "",
    @Column(name = "city", nullable = false)
    var city: String = "",
    @Column(name = "address", nullable = false)
    var address: String = "",
    @Column(name = "status", nullable = false)
    var status: String = "ACTIVE",
) : BaseActorAuditEntity()
