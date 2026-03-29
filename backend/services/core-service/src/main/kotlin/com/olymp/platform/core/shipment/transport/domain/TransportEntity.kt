package com.olymp.platform.core.shipment.transport.domain

import com.olymp.platform.core.shipment.shared.ShipmentAuditedEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.util.UUID

@Entity
@Table(name = "transport_type_ref")
class TransportEntity(
    @Id
    @Column(name = "transport_id", nullable = false)
    var transportId: UUID = UUID.randomUUID(),

    @Enumerated(EnumType.STRING)
    @Column(name = "code", nullable = false)
    var code: TransportCode,

    @Column(name = "name", nullable = false)
    var name: String,

    @Column(name = "payload_tons", nullable = false, precision = 10, scale = 3)
    var payloadTons: BigDecimal,

    @Column(name = "inner_width_m", nullable = false, precision = 10, scale = 3)
    var innerWidthMeters: BigDecimal,

    @Column(name = "inner_height_m", nullable = false, precision = 10, scale = 3)
    var innerHeightMeters: BigDecimal,

    @Column(name = "inner_length_m", nullable = false, precision = 10, scale = 3)
    var innerLengthMeters: BigDecimal,

    @Column(name = "active", nullable = false)
    var active: Boolean = true,
) : ShipmentAuditedEntity()
