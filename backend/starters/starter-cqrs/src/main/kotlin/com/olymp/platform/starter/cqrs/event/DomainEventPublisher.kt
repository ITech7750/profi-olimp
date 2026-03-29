package com.olymp.platform.starter.cqrs.event

interface DomainEventPublisher {
    fun publish(event: DomainEvent)
}

