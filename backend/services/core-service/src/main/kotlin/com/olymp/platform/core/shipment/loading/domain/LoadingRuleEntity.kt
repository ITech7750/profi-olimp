package com.olymp.platform.core.shipment.loading.domain

import com.olymp.platform.core.shipment.pipe.domain.PipeEntity
import com.olymp.platform.core.shipment.shared.ShipmentAuditedEntity
import com.olymp.platform.core.shipment.transport.domain.TransportEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "loading_rule")
class LoadingRuleEntity(
    @Id
    @Column(name = "loading_rule_id", nullable = false)
    var loadingRuleId: UUID = UUID.randomUUID(),

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pipe_id", nullable = false)
    var pipeSpec: PipeEntity,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transport_id", nullable = false)
    var transport: TransportEntity,

    @Column(name = "min_units", nullable = false)
    var minUnits: Int,

    @Column(name = "max_units", nullable = false)
    var maxUnits: Int,

    @Column(name = "active", nullable = false)
    var active: Boolean = true,
) : ShipmentAuditedEntity()
