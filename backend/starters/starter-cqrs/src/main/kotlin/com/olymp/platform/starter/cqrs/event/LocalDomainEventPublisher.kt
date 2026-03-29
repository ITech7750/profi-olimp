package com.olymp.platform.starter.cqrs.event

import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Component

@Component
class LocalDomainEventPublisher(
    private val applicationEventPublisher: ApplicationEventPublisher,
) : DomainEventPublisher {
    override fun publish(event: DomainEvent) {
        applicationEventPublisher.publishEvent(event)
    }
}

