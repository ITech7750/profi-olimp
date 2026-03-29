package com.olymp.platform.starter.kafka.config

class TopicNamingConvention(
    private val kafkaSupportProperties: KafkaSupportProperties,
) {
    fun domainEventTopic(name: String): String = "${kafkaSupportProperties.topicPrefix}.${name}"
}

