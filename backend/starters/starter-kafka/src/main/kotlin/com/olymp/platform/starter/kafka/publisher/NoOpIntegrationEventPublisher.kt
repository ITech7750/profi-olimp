package com.olymp.platform.starter.kafka.publisher

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.stereotype.Component

@Component
@ConditionalOnMissingBean(IntegrationEventPublisher::class)
class NoOpIntegrationEventPublisher : IntegrationEventPublisher {
    override fun publish(
        topic: String,
        key: String,
        eventType: String,
        payload: Any,
    ) = Unit
}

