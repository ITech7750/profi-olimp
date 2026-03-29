package com.olymp.platform.core.shipment.thickness.domain

import com.olymp.platform.core.shipment.shared.ShipmentAuditedEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "pipe_wall_thickness_ref")
class ThicknessEntity(
    @Id
    @Column(name = "thickness_id", nullable = false)
    var thicknessId: UUID = UUID.randomUUID(),

    @Column(name = "value_mm", nullable = false)
    var valueMm: Int,

    @Column(name = "active", nullable = false)
    var active: Boolean = true,
) : ShipmentAuditedEntity()
