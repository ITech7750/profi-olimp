package com.olymp.platform.core.shipment.calculation.domain

import com.olymp.platform.core.shipment.pipe.domain.PipeEntity
import com.olymp.platform.core.shipment.shared.ShipmentAuditedEntity
import com.olymp.platform.core.shipment.transport.domain.TransportEntity
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "shipment_calculation")
class CalculationEntity(
    @Id
    @Column(name = "calculation_id", nullable = false)
    var calculationId: UUID = UUID.randomUUID(),

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pipe_id", nullable = false)
    var pipeSpec: PipeEntity,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "preferred_transport_id")
    var preferredTransport: TransportEntity? = null,

    @Column(name = "requested_quantity", nullable = false)
    var requestedQuantity: Int,

    @Column(name = "status", nullable = false)
    var status: String = "CALCULATED",

    @OneToMany(mappedBy = "calculation", cascade = [CascadeType.ALL], orphanRemoval = true)
    var options: MutableList<CalculationOptionEntity> = mutableListOf(),
) : ShipmentAuditedEntity() {

    fun replaceOptions(newOptions: List<CalculationOptionEntity>) {
        options.clear()
        options.addAll(newOptions.onEach { it.calculation = this })
    }
}
