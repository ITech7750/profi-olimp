package com.olymp.platform.starter.mapping.pattern

interface CreateRequestMapper<REQ, ENTITY> {
    fun toNewEntity(request: REQ): ENTITY
}

interface UpdateRequestMapper<REQ, ENTITY> {
    fun applyUpdate(
        request: REQ,
        target: ENTITY,
    ): ENTITY
}

interface EntityResponseMapper<ENTITY, RESPONSE> {
    fun toResponse(entity: ENTITY): RESPONSE
}

interface ReadModelMapper<PROJECTION, RESPONSE> {
    fun toResponse(projection: PROJECTION): RESPONSE
}
