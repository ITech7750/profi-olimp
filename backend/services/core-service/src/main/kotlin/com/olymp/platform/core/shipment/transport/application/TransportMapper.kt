package com.olymp.platform.core.shipment.transport.application

import com.olymp.platform.core.shipment.transport.domain.TransportEntity
import com.olymp.platform.core.shipment.transport.dto.TransportResponse
import com.olymp.platform.core.shipment.transport.dto.TransportUpsertRequest
import com.olymp.platform.starter.mapping.config.PlatformMapperConfig
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget

@Mapper(config = PlatformMapperConfig::class)
interface TransportMapper {

    fun toResponse(entity: TransportEntity): TransportResponse

    @Mapping(target = "transportId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun toNewEntity(request: TransportUpsertRequest): TransportEntity

    @Mapping(target = "transportId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    fun applyUpdate(
        request: TransportUpsertRequest,
        @MappingTarget entity: TransportEntity,
    ): TransportEntity
}
