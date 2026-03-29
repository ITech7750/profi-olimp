package com.olymp.platform.starter.kafka.publisher

import com.olymp.platform.starter.kafka.config.TopicNamingConvention
import com.olymp.platform.starter.kafka.model.EventEnvelope
import org.springframework.kafka.core.KafkaTemplate
import java.time.OffsetDateTime
import java.util.UUID

class KafkaIntegrationEventPublisher(
    private val kafkaTemplate: KafkaTemplate<String, EventEnvelope<Any>>,
    private val topicNamingConvention: TopicNamingConvention,
) : IntegrationEventPublisher {
    override fun publish(
        topic: String,
        key: String,
        eventType: String,
        payload: Any,
    ) {
        kafkaTemplate.send(
            topicNamingConvention.domainEventTopic(topic),
            key,
            EventEnvelope(
                eventId = UUID.randomUUID(),
                eventType = eventType,
                source = "core-service",
                occurredAt = OffsetDateTime.now(),
                payload = payload,
            ),
        )
    }
}

