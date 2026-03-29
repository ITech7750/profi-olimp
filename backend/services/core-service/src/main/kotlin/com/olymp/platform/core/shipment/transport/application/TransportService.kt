package com.olymp.platform.core.shipment.transport.application

import com.olymp.platform.core.shipment.transport.dto.TransportResponse
import com.olymp.platform.core.shipment.transport.dto.TransportUpsertRequest
import com.olymp.platform.core.shipment.transport.infrastructure.TransportJpaRepository
import com.olymp.platform.starter.crudjpa.repository.deleteRequired
import com.olymp.platform.starter.crudjpa.repository.existsOrConflict
import com.olymp.platform.starter.crudjpa.repository.getRequired
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import com.olymp.platform.starter.web.paging.toPageResponse
import com.olymp.platform.starter.web.paging.toPageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class TransportService(
    private val transportJpaRepository: TransportJpaRepository,
    private val transportMapper: TransportMapper,
) {

    @Transactional
    fun create(request: TransportUpsertRequest): TransportResponse {
        existsOrConflict(
            exists = transportJpaRepository.existsByCode(request.code),
            message = "Транспорт с кодом ${request.code} уже существует",
            details = mapOf("code" to request.code.name),
        )
        return transportMapper.toResponse(
            transportJpaRepository.save(transportMapper.toNewEntity(request)),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<TransportResponse> = transportJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(transportMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(transportId: UUID): TransportResponse = transportMapper.toResponse(
        transportJpaRepository.getRequired(transportId, "Transport type"),
    )

    @Transactional
    fun update(
        transportId: UUID,
        request: TransportUpsertRequest,
    ): TransportResponse {
        val current = transportJpaRepository.getRequired(transportId, "Transport type")
        existsOrConflict(
            exists = transportJpaRepository.existsByCodeAndTransportIdNot(request.code, transportId),
            message = "Транспорт с кодом ${request.code} уже существует",
            details = mapOf("code" to request.code.name),
        )
        return transportMapper.toResponse(
            transportJpaRepository.save(transportMapper.applyUpdate(request, current)),
        )
    }

    @Transactional
    fun delete(transportId: UUID) {
        transportJpaRepository.deleteRequired(transportId, "Transport type")
    }
}
