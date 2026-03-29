package com.olymp.platform.core.shipment.pipe.application

import com.olymp.platform.core.shipment.diameter.infrastructure.DiameterJpaRepository
import com.olymp.platform.core.shipment.pipe.dto.PipeResponse
import com.olymp.platform.core.shipment.pipe.dto.PipeUpsertRequest
import com.olymp.platform.core.shipment.pipe.infrastructure.PipeJpaRepository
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
class PipeService(
    private val pipeJpaRepository: PipeJpaRepository,
    private val diameterJpaRepository: DiameterJpaRepository,
    private val thicknessJpaRepository: ThicknessJpaRepository,
    private val pipeMapper: PipeMapper,
) {

    @Transactional
    fun create(request: PipeUpsertRequest): PipeResponse {
        val diameter = diameterJpaRepository.getRequired(request.diameterId, "Pipe diameter")
        val thickness = thicknessJpaRepository.getRequired(request.thicknessId, "Pipe wall thickness")
        existsOrConflict(
            exists = pipeJpaRepository.existsByDiameter_DiameterIdAndThickness_ThicknessIdAndLengthMeters(
                request.diameterId,
                request.thicknessId,
                request.lengthMeters,
            ),
            message = "Сортамент с таким диаметром, стенкой и длиной уже существует",
            details = mapOf(
                "diameterId" to request.diameterId,
                "thicknessId" to request.thicknessId,
                "lengthMeters" to request.lengthMeters,
            ),
        )
        return pipeMapper.toResponse(
            pipeJpaRepository.save(
                pipeMapper.toNewEntity(request, diameter, thickness),
            ),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<PipeResponse> = pipeJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(pipeMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(pipeId: UUID): PipeResponse = pipeMapper.toResponse(
        pipeJpaRepository.getRequired(pipeId, "Pipe specification"),
    )

    @Transactional
    fun update(
        pipeId: UUID,
        request: PipeUpsertRequest,
    ): PipeResponse {
        val current = pipeJpaRepository.getRequired(pipeId, "Pipe specification")
        val diameter = diameterJpaRepository.getRequired(request.diameterId, "Pipe diameter")
        val thickness = thicknessJpaRepository.getRequired(request.thicknessId, "Pipe wall thickness")
        existsOrConflict(
            exists = pipeJpaRepository.existsByDiameter_DiameterIdAndThickness_ThicknessIdAndLengthMetersAndPipeIdNot(
                request.diameterId,
                request.thicknessId,
                request.lengthMeters,
                pipeId,
            ),
            message = "Сортамент с таким диаметром, стенкой и длиной уже существует",
            details = mapOf(
                "diameterId" to request.diameterId,
                "thicknessId" to request.thicknessId,
                "lengthMeters" to request.lengthMeters,
            ),
        )
        return pipeMapper.toResponse(
            pipeJpaRepository.save(
                pipeMapper.applyUpdate(request, diameter, thickness, current),
            ),
        )
    }

    @Transactional
    fun delete(pipeId: UUID) {
        pipeJpaRepository.deleteRequired(pipeId, "Pipe specification")
    }
}
