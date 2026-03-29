package com.olymp.platform.core.shipment.diameter.application

import com.olymp.platform.core.shipment.diameter.dto.DiameterResponse
import com.olymp.platform.core.shipment.diameter.dto.DiameterUpsertRequest
import com.olymp.platform.core.shipment.diameter.infrastructure.DiameterJpaRepository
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
class DiameterService(
    private val diameterJpaRepository: DiameterJpaRepository,
    private val diameterMapper: DiameterMapper,
) {

    @Transactional
    fun create(request: DiameterUpsertRequest): DiameterResponse {
        existsOrConflict(
            exists = diameterJpaRepository.existsByValueMm(request.valueMm),
            message = "Диаметр ${request.valueMm} мм уже существует",
            details = mapOf("valueMm" to request.valueMm),
        )
        return diameterMapper.toResponse(
            diameterJpaRepository.save(diameterMapper.toNewEntity(request)),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<DiameterResponse> = diameterJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(diameterMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(diameterId: UUID): DiameterResponse = diameterMapper.toResponse(
        diameterJpaRepository.getRequired(diameterId, "Pipe diameter"),
    )

    @Transactional
    fun update(
        diameterId: UUID,
        request: DiameterUpsertRequest,
    ): DiameterResponse {
        val current = diameterJpaRepository.getRequired(diameterId, "Pipe diameter")
        existsOrConflict(
            exists = diameterJpaRepository.existsByValueMmAndDiameterIdNot(request.valueMm, diameterId),
            message = "Диаметр ${request.valueMm} мм уже существует",
            details = mapOf("valueMm" to request.valueMm),
        )
        return diameterMapper.toResponse(
            diameterJpaRepository.save(diameterMapper.applyUpdate(request, current)),
        )
    }

    @Transactional
    fun delete(diameterId: UUID) {
        diameterJpaRepository.deleteRequired(diameterId, "Pipe diameter")
    }
}
