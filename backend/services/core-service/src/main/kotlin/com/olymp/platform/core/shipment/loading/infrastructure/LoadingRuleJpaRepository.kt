package com.olymp.platform.core.shipment.loading.infrastructure

import com.olymp.platform.core.shipment.loading.domain.LoadingRuleEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface LoadingRuleJpaRepository : JpaRepository<LoadingRuleEntity, UUID> {
    fun existsByPipeSpec_PipeIdAndTransport_TransportId(
        pipeId: UUID,
        transportId: UUID,
    ): Boolean

    fun existsByPipeSpec_PipeIdAndTransport_TransportIdAndLoadingRuleIdNot(
        pipeId: UUID,
        transportId: UUID,
        loadingRuleId: UUID,
    ): Boolean

    fun findAllByPipeSpec_PipeIdAndActiveTrue(pipeId: UUID): List<LoadingRuleEntity>
}
