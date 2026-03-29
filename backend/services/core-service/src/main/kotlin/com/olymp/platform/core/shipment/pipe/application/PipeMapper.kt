package com.olymp.platform.core.shipment.pipe.application

import com.olymp.platform.core.shipment.diameter.domain.DiameterEntity
import com.olymp.platform.core.shipment.pipe.domain.PipeEntity
import com.olymp.platform.core.shipment.pipe.dto.PipeResponse
import com.olymp.platform.core.shipment.pipe.dto.PipeUpsertRequest
import com.olymp.platform.core.shipment.thickness.domain.ThicknessEntity
import com.olymp.platform.starter.mapping.config.PlatformMapperConfig
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget

@Mapper(config = PlatformMapperConfig::class)
interface PipeMapper {

    @Mapping(target = "diameterId", source = "diameter.diameterId")
    @Mapping(target = "diameterValueMm", source = "diameter.valueMm")
    @Mapping(target = "thicknessId", source = "thickness.thicknessId")
    @Mapping(target = "thicknessValueMm", source = "thickness.valueMm")
    fun toResponse(entity: PipeEntity): PipeResponse

    @Mapping(target = "pipeId", ignore = true)
    @Mapping(target = "diameter", source = "diameter")
    @Mapping(target = "thickness", source = "thickness")
    @Mapping(target = "active", source = "request.active")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun toNewEntity(
        request: PipeUpsertRequest,
        diameter: DiameterEntity,
        thickness: ThicknessEntity,
    ): PipeEntity

    @Mapping(target = "pipeId", ignore = true)
    @Mapping(target = "diameter", source = "diameter")
    @Mapping(target = "thickness", source = "thickness")
    @Mapping(target = "active", source = "request.active")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun applyUpdate(
        request: PipeUpsertRequest,
        diameter: DiameterEntity,
        thickness: ThicknessEntity,
        @MappingTarget entity: PipeEntity,
    ): PipeEntity
}
