package com.olymp.platform.core.shipment.pipe.domain

import com.olymp.platform.core.shipment.diameter.domain.DiameterEntity
import com.olymp.platform.core.shipment.shared.ShipmentAuditedEntity
import com.olymp.platform.core.shipment.thickness.domain.ThicknessEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.util.UUID

@Entity
@Table(name = "pipe_spec")
class PipeEntity(
    @Id
    @Column(name = "pipe_id", nullable = false)
    var pipeId: UUID = UUID.randomUUID(),

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "diameter_id", nullable = false)
    var diameter: DiameterEntity,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "thickness_id", nullable = false)
    var thickness: ThicknessEntity,

    @Column(name = "weight_min_tons", nullable = false, precision = 10, scale = 3)
    var weightMinTons: BigDecimal,

    @Column(name = "weight_max_tons", nullable = false, precision = 10, scale = 3)
    var weightMaxTons: BigDecimal,

    @Column(name = "length_m", nullable = false, precision = 10, scale = 3)
    var lengthMeters: BigDecimal,

    @Column(name = "active", nullable = false)
    var active: Boolean = true,
) : ShipmentAuditedEntity()
