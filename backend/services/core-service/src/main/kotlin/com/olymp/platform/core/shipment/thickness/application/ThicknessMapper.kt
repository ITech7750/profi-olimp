package com.olymp.platform.core.shipment.thickness.application

import com.olymp.platform.core.shipment.thickness.domain.ThicknessEntity
import com.olymp.platform.core.shipment.thickness.dto.ThicknessResponse
import com.olymp.platform.core.shipment.thickness.dto.ThicknessUpsertRequest
import com.olymp.platform.starter.mapping.config.PlatformMapperConfig
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget

@Mapper(config = PlatformMapperConfig::class)
interface ThicknessMapper {

    fun toResponse(entity: ThicknessEntity): ThicknessResponse

    @Mapping(target = "thicknessId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun toNewEntity(request: ThicknessUpsertRequest): ThicknessEntity

    @Mapping(target = "thicknessId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun applyUpdate(
        request: ThicknessUpsertRequest,
        @MappingTarget entity: ThicknessEntity,
    ): ThicknessEntity
}
