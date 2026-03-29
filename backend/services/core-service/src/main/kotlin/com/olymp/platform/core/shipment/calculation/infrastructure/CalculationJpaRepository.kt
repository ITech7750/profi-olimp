package com.olymp.platform.core.shipment.calculation.infrastructure

import com.olymp.platform.core.shipment.calculation.domain.CalculationEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface CalculationJpaRepository : JpaRepository<CalculationEntity, UUID> {

    @EntityGraph(
        attributePaths = [
            "pipeSpec",
            "pipeSpec.diameter",
            "pipeSpec.thickness",
            "preferredTransport",
            "options",
            "options.transport",
        ],
    )
    override fun findAll(pageable: Pageable): Page<CalculationEntity>

    @EntityGraph(
        attributePaths = [
            "pipeSpec",
            "pipeSpec.diameter",
            "pipeSpec.thickness",
            "preferredTransport",
            "options",
            "options.transport",
        ],
    )
    override fun findById(id: UUID): Optional<CalculationEntity>
}
