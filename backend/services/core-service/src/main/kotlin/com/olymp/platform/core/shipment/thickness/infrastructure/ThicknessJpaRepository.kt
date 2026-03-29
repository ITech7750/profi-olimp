package com.olymp.platform.core.shipment.thickness.infrastructure

import com.olymp.platform.core.shipment.thickness.domain.ThicknessEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ThicknessJpaRepository : JpaRepository<ThicknessEntity, UUID> {
    fun existsByValueMm(valueMm: Int): Boolean

    fun existsByValueMmAndThicknessIdNot(
        valueMm: Int,
        thicknessId: UUID,
    ): Boolean
}
