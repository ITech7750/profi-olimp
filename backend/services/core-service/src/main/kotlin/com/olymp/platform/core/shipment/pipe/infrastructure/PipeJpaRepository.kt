package com.olymp.platform.core.shipment.pipe.infrastructure

import com.olymp.platform.core.shipment.pipe.domain.PipeEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.math.BigDecimal
import java.util.UUID

interface PipeJpaRepository : JpaRepository<PipeEntity, UUID> {
    fun existsByDiameter_DiameterIdAndThickness_ThicknessIdAndLengthMeters(
        diameterId: UUID,
        thicknessId: UUID,
        lengthMeters: BigDecimal,
    ): Boolean

    fun existsByDiameter_DiameterIdAndThickness_ThicknessIdAndLengthMetersAndPipeIdNot(
        diameterId: UUID,
        thicknessId: UUID,
        lengthMeters: BigDecimal,
        pipeId: UUID,
    ): Boolean
}
