package com.olymp.platform.core.shipment.loading.application

import com.olymp.platform.core.shipment.loading.domain.LoadingRuleEntity
import com.olymp.platform.core.shipment.loading.dto.LoadingRuleResponse
import com.olymp.platform.core.shipment.loading.dto.LoadingRuleUpsertRequest
import com.olymp.platform.core.shipment.pipe.domain.PipeEntity
import com.olymp.platform.core.shipment.transport.domain.TransportEntity
import com.olymp.platform.starter.mapping.config.PlatformMapperConfig
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget

@Mapper(config = PlatformMapperConfig::class)
interface LoadingRuleMapper {

    @Mapping(target = "pipeId", source = "pipeSpec.pipeId")
    @Mapping(target = "diameterValueMm", source = "pipeSpec.diameter.valueMm")
    @Mapping(target = "thicknessValueMm", source = "pipeSpec.thickness.valueMm")
    @Mapping(target = "transportId", source = "transport.transportId")
    @Mapping(target = "transportCode", source = "transport.code")
    @Mapping(target = "transportName", source = "transport.name")
    fun toResponse(entity: LoadingRuleEntity): LoadingRuleResponse

    @Mapping(target = "loadingRuleId", ignore = true)
    @Mapping(target = "pipeSpec", source = "pipe")
    @Mapping(target = "transport", source = "transport")
    @Mapping(target = "active", source = "request.active")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun toNewEntity(
        request: LoadingRuleUpsertRequest,
        pipe: PipeEntity,
        transport: TransportEntity,
    ): LoadingRuleEntity

    @Mapping(target = "loadingRuleId", ignore = true)
    @Mapping(target = "pipeSpec", source = "pipe")
    @Mapping(target = "transport", source = "transport")
    @Mapping(target = "active", source = "request.active")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun applyUpdate(
        request: LoadingRuleUpsertRequest,
        pipe: PipeEntity,
        transport: TransportEntity,
        @MappingTarget entity: LoadingRuleEntity,
    ): LoadingRuleEntity
}
