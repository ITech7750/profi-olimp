package com.olymp.platform.core.shipment.transport.infrastructure

import com.olymp.platform.core.shipment.transport.domain.TransportCode
import com.olymp.platform.core.shipment.transport.domain.TransportEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface TransportJpaRepository : JpaRepository<TransportEntity, UUID> {
    fun existsByCode(code: TransportCode): Boolean

    fun existsByCodeAndTransportIdNot(
        code: TransportCode,
        transportId: UUID,
    ): Boolean
}
