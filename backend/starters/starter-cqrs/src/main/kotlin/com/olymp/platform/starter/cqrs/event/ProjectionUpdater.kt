package com.olymp.platform.starter.cqrs.event

import kotlin.reflect.KClass

interface ProjectionUpdater<E : DomainEvent> {
    fun supports(): KClass<E>
    fun apply(event: E)
}

