package com.olymp.platform.core.shipment.calculation.domain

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
@Table(name = "shipment_calculation_option")
class CalculationOptionEntity(
    @Id
    @Column(name = "option_id", nullable = false)
    var optionId: UUID = UUID.randomUUID(),

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "calculation_id", nullable = false)
    var calculation: CalculationEntity,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transport_id", nullable = false)
    var transport: TransportEntity,

    @Column(name = "required_units", nullable = false)
    var requiredUnits: Int,

    @Column(name = "capacity_per_unit", nullable = false)
    var capacityPerUnit: Int,

    @Column(name = "total_capacity", nullable = false)
    var totalCapacity: Int,

    @Column(name = "spare_capacity", nullable = false)
    var spareCapacity: Int,

    @Column(name = "last_unit_load", nullable = false)
    var lastUnitLoad: Int,
) : ShipmentAuditedEntity()
