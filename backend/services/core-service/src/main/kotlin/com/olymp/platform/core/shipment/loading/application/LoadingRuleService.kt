package com.olymp.platform.core.shipment.loading.application

import com.olymp.platform.core.shipment.loading.dto.LoadingRuleResponse
import com.olymp.platform.core.shipment.loading.dto.LoadingRuleUpsertRequest
import com.olymp.platform.core.shipment.loading.infrastructure.LoadingRuleJpaRepository
import com.olymp.platform.core.shipment.pipe.infrastructure.PipeJpaRepository
import com.olymp.platform.core.shipment.transport.infrastructure.TransportJpaRepository
import com.olymp.platform.starter.crudjpa.repository.deleteRequired
import com.olymp.platform.starter.crudjpa.repository.existsOrConflict
import com.olymp.platform.starter.crudjpa.repository.getRequired
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.error.ConflictException
import com.olymp.platform.starter.web.paging.PageQuery
import com.olymp.platform.starter.web.paging.toPageResponse
import com.olymp.platform.starter.web.paging.toPageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class LoadingRuleService(
    private val loadingRuleJpaRepository: LoadingRuleJpaRepository,
    private val pipeJpaRepository: PipeJpaRepository,
    private val transportJpaRepository: TransportJpaRepository,
    private val loadingRuleMapper: LoadingRuleMapper,
) {

    @Transactional
    fun create(request: LoadingRuleUpsertRequest): LoadingRuleResponse {
        val pipe = pipeJpaRepository.getRequired(request.pipeId, "Pipe specification")
        val transport = transportJpaRepository.getRequired(request.transportId, "Transport type")
        validateCompatibility(pipe.lengthMeters.toDouble(), pipe.weightMaxTons.toDouble(), transport.innerLengthMeters.toDouble(), transport.payloadTons.toDouble())
        existsOrConflict(
            exists = loadingRuleJpaRepository.existsByPipeSpec_PipeIdAndTransport_TransportId(request.pipeId, request.transportId),
            message = "Норма загрузки для такого сортамента и транспорта уже существует",
            details = mapOf("pipeId" to request.pipeId, "transportId" to request.transportId),
        )
        return loadingRuleMapper.toResponse(
            loadingRuleJpaRepository.save(
                loadingRuleMapper.toNewEntity(request, pipe, transport),
            ),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<LoadingRuleResponse> = loadingRuleJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(loadingRuleMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(loadingRuleId: UUID): LoadingRuleResponse = loadingRuleMapper.toResponse(
        loadingRuleJpaRepository.getRequired(loadingRuleId, "Loading rule"),
    )

    @Transactional
    fun update(
        loadingRuleId: UUID,
        request: LoadingRuleUpsertRequest,
    ): LoadingRuleResponse {
        val current = loadingRuleJpaRepository.getRequired(loadingRuleId, "Loading rule")
        val pipe = pipeJpaRepository.getRequired(request.pipeId, "Pipe specification")
        val transport = transportJpaRepository.getRequired(request.transportId, "Transport type")
        validateCompatibility(pipe.lengthMeters.toDouble(), pipe.weightMaxTons.toDouble(), transport.innerLengthMeters.toDouble(), transport.payloadTons.toDouble())
        existsOrConflict(
            exists = loadingRuleJpaRepository.existsByPipeSpec_PipeIdAndTransport_TransportIdAndLoadingRuleIdNot(
                request.pipeId,
                request.transportId,
                loadingRuleId,
            ),
            message = "Норма загрузки для такого сортамента и транспорта уже существует",
            details = mapOf("pipeId" to request.pipeId, "transportId" to request.transportId),
        )
        return loadingRuleMapper.toResponse(
            loadingRuleJpaRepository.save(
                loadingRuleMapper.applyUpdate(request, pipe, transport, current),
            ),
        )
    }

    @Transactional
    fun delete(loadingRuleId: UUID) {
        loadingRuleJpaRepository.deleteRequired(loadingRuleId, "Loading rule")
    }

    private fun validateCompatibility(
        pipeLengthMeters: Double,
        pipeWeightMaxTons: Double,
        transportLengthMeters: Double,
        transportPayloadTons: Double,
    ) {
        if (pipeLengthMeters > transportLengthMeters) {
            throw ConflictException("Длина трубы превышает полезную длину транспорта")
        }
        if (pipeWeightMaxTons > transportPayloadTons) {
            throw ConflictException("Вес трубы превышает грузоподъемность транспорта")
        }
    }
}
