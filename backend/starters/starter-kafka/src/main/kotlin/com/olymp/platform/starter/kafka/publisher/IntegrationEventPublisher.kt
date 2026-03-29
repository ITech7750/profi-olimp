package com.olymp.platform.starter.kafka.publisher

interface IntegrationEventPublisher {
    fun publish(
        topic: String,
        key: String,
        eventType: String,
        payload: Any,
    )
}

