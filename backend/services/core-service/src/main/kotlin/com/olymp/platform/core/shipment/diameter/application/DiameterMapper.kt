package com.olymp.platform.core.shipment.diameter.application

import com.olymp.platform.core.shipment.diameter.domain.DiameterEntity
import com.olymp.platform.core.shipment.diameter.dto.DiameterResponse
import com.olymp.platform.core.shipment.diameter.dto.DiameterUpsertRequest
import com.olymp.platform.starter.mapping.config.PlatformMapperConfig
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget

@Mapper(config = PlatformMapperConfig::class)
interface DiameterMapper {

    fun toResponse(entity: DiameterEntity): DiameterResponse

    @Mapping(target = "diameterId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun toNewEntity(request: DiameterUpsertRequest): DiameterEntity

    @Mapping(target = "diameterId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun applyUpdate(
        request: DiameterUpsertRequest,
        @MappingTarget entity: DiameterEntity,
    ): DiameterEntity
}
