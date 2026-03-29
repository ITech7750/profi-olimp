package com.olymp.platform.starter.kafka.config

import com.fasterxml.jackson.databind.ObjectMapper
import com.olymp.platform.starter.kafka.model.EventEnvelope
import com.olymp.platform.starter.kafka.publisher.IntegrationEventPublisher
import com.olymp.platform.starter.kafka.publisher.KafkaIntegrationEventPublisher
import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.producer.ProducerConfig
import org.apache.kafka.common.serialization.StringDeserializer
import org.apache.kafka.common.serialization.StringSerializer
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.autoconfigure.kafka.KafkaProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.core.ConsumerFactory
import org.springframework.kafka.core.DefaultKafkaConsumerFactory
import org.springframework.kafka.core.DefaultKafkaProducerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.core.ProducerFactory
import org.springframework.kafka.support.serializer.JsonDeserializer
import org.springframework.kafka.support.serializer.JsonSerializer

@Configuration
@EnableConfigurationProperties(KafkaSupportProperties::class)
class KafkaSupportConfiguration {

    @Bean
    fun topicNamingConvention(
        kafkaSupportProperties: KafkaSupportProperties,
    ) = TopicNamingConvention(kafkaSupportProperties)

    @Bean
    @ConditionalOnProperty(prefix = "app.kafka", name = ["enabled"], havingValue = "true")
    fun eventEnvelopeProducerFactory(
        kafkaProperties: KafkaProperties,
    ): ProducerFactory<String, EventEnvelope<Any>> {
        val properties = kafkaProperties.buildProducerProperties().toMutableMap()
        properties[ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG] = StringSerializer::class.java
        properties[ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG] = JsonSerializer::class.java
        return DefaultKafkaProducerFactory(properties)
    }

    @Bean
    @ConditionalOnProperty(prefix = "app.kafka", name = ["enabled"], havingValue = "true")
    fun eventEnvelopeKafkaTemplate(
        producerFactory: ProducerFactory<String, EventEnvelope<Any>>,
    ): KafkaTemplate<String, EventEnvelope<Any>> = KafkaTemplate(producerFactory)

    @Bean
    @ConditionalOnProperty(prefix = "app.kafka", name = ["enabled"], havingValue = "true")
    fun eventEnvelopeConsumerFactory(
        kafkaProperties: KafkaProperties,
        objectMapper: ObjectMapper,
    ): ConsumerFactory<String, EventEnvelope<Any>> {
        val valueDeserializer = JsonDeserializer(EventEnvelope::class.java, objectMapper, false).apply {
            addTrustedPackages("*")
        }
        val properties = kafkaProperties.buildConsumerProperties().toMutableMap()
        properties[ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG] = StringDeserializer::class.java
        properties[ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG] = JsonDeserializer::class.java
        return DefaultKafkaConsumerFactory(properties, StringDeserializer(), valueDeserializer as JsonDeserializer<EventEnvelope<Any>>)
    }

    @Bean
    @ConditionalOnProperty(prefix = "app.kafka", name = ["enabled"], havingValue = "true")
    fun kafkaIntegrationEventPublisher(
        kafkaTemplate: KafkaTemplate<String, EventEnvelope<Any>>,
        topicNamingConvention: TopicNamingConvention,
    ): IntegrationEventPublisher = KafkaIntegrationEventPublisher(kafkaTemplate, topicNamingConvention)
}

