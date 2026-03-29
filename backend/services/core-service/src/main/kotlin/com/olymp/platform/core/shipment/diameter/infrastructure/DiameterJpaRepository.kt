package com.olymp.platform.core.shipment.diameter.infrastructure

import com.olymp.platform.core.shipment.diameter.domain.DiameterEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface DiameterJpaRepository : JpaRepository<DiameterEntity, UUID> {
    fun existsByValueMm(valueMm: Int): Boolean

    fun existsByValueMmAndDiameterIdNot(
        valueMm: Int,
        diameterId: UUID,
    ): Boolean
}
