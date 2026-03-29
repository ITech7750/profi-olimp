package com.olymp.platform.core.shipment.calculation.application

import com.olymp.platform.core.shipment.calculation.domain.CalculationEntity
import com.olymp.platform.core.shipment.calculation.domain.CalculationOptionEntity
import com.olymp.platform.core.shipment.calculation.domain.service.LoadingCandidate
import com.olymp.platform.core.shipment.calculation.domain.service.TransportSelectionPolicy
import com.olymp.platform.core.shipment.calculation.dto.CalculationCreateRequest
import com.olymp.platform.core.shipment.calculation.dto.CalculationResponse
import com.olymp.platform.core.shipment.calculation.dto.CalculationSummaryResponse
import com.olymp.platform.core.shipment.calculation.infrastructure.CalculationJpaRepository
import com.olymp.platform.core.shipment.loading.infrastructure.LoadingRuleJpaRepository
import com.olymp.platform.core.shipment.pipe.infrastructure.PipeJpaRepository
import com.olymp.platform.core.shipment.transport.infrastructure.TransportJpaRepository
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
class CalculationService(
    private val calculationJpaRepository: CalculationJpaRepository,
    private val pipeJpaRepository: PipeJpaRepository,
    private val transportJpaRepository: TransportJpaRepository,
    private val loadingRuleJpaRepository: LoadingRuleJpaRepository,
    private val calculationMapper: CalculationMapper,
    private val transportSelectionPolicy: TransportSelectionPolicy,
) {

    @Transactional
    fun create(request: CalculationCreateRequest): CalculationResponse {
        val pipe = pipeJpaRepository.getRequired(request.pipeId, "Pipe specification")
        val preferredTransport = request.preferredTransportId?.let {
            transportJpaRepository.getRequired(it, "Transport type")
        }

        val availableRules = loadingRuleJpaRepository.findAllByPipeSpec_PipeIdAndActiveTrue(request.pipeId)
            .filter { rule -> preferredTransport == null || rule.transport.transportId == preferredTransport.transportId }

        if (availableRules.isEmpty()) {
            throw ConflictException(
                "Для выбранного сортамента нет активных норм загрузки",
                mapOf("pipeId" to request.pipeId, "preferredTransportId" to request.preferredTransportId),
            )
        }

        val options = transportSelectionPolicy.buildOptions(
            requestedQuantity = request.requestedQuantity,
            candidates = availableRules.map { rule ->
                LoadingCandidate(
                    transportId = rule.transport.transportId,
                    transportName = rule.transport.name,
                    capacityPerUnit = rule.maxUnits,
                )
            },
        )

        val calculation = CalculationEntity(
            pipeSpec = pipe,
            preferredTransport = preferredTransport,
            requestedQuantity = request.requestedQuantity,
        )
        calculation.replaceOptions(
            options.map { option ->
                CalculationOptionEntity(
                    calculation = calculation,
                    transport = availableRules.first { it.transport.transportId == option.transportId }.transport,
                    requiredUnits = option.requiredUnits,
                    capacityPerUnit = option.capacityPerUnit,
                    totalCapacity = option.totalCapacity,
                    spareCapacity = option.spareCapacity,
                    lastUnitLoad = option.lastUnitLoad,
                )
            },
        )

        return calculationMapper.toResponse(
            calculationJpaRepository.save(calculation),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<CalculationSummaryResponse> = calculationJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(calculationMapper::toSummaryResponse)

    @Transactional(readOnly = true)
    fun get(calculationId: UUID): CalculationResponse = calculationMapper.toResponse(
        calculationJpaRepository.getRequired(calculationId, "Shipment calculation"),
    )
}
