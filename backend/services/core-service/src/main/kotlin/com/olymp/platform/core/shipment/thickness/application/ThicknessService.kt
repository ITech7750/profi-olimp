package com.olymp.platform.core.shipment.thickness.application

import com.olymp.platform.core.shipment.thickness.dto.ThicknessResponse
import com.olymp.platform.core.shipment.thickness.dto.ThicknessUpsertRequest
import com.olymp.platform.core.shipment.thickness.infrastructure.ThicknessJpaRepository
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
class ThicknessService(
    private val thicknessJpaRepository: ThicknessJpaRepository,
    private val thicknessMapper: ThicknessMapper,
) {

    @Transactional
    fun create(request: ThicknessUpsertRequest): ThicknessResponse {
        existsOrConflict(
            exists = thicknessJpaRepository.existsByValueMm(request.valueMm),
            message = "Толщина стенки ${request.valueMm} мм уже существует",
            details = mapOf("valueMm" to request.valueMm),
        )
        return thicknessMapper.toResponse(
            thicknessJpaRepository.save(thicknessMapper.toNewEntity(request)),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<ThicknessResponse> = thicknessJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(thicknessMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(thicknessId: UUID): ThicknessResponse = thicknessMapper.toResponse(
        thicknessJpaRepository.getRequired(thicknessId, "Pipe wall thickness"),
    )

    @Transactional
    fun update(
        thicknessId: UUID,
        request: ThicknessUpsertRequest,
    ): ThicknessResponse {
        val current = thicknessJpaRepository.getRequired(thicknessId, "Pipe wall thickness")
        existsOrConflict(
            exists = thicknessJpaRepository.existsByValueMmAndThicknessIdNot(request.valueMm, thicknessId),
            message = "Толщина стенки ${request.valueMm} мм уже существует",
            details = mapOf("valueMm" to request.valueMm),
        )
        return thicknessMapper.toResponse(
            thicknessJpaRepository.save(thicknessMapper.applyUpdate(request, current)),
        )
    }

    @Transactional
    fun delete(thicknessId: UUID) {
        thicknessJpaRepository.deleteRequired(thicknessId, "Pipe wall thickness")
    }
}
