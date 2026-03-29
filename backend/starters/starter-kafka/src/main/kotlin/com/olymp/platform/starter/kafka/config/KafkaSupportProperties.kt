package com.olymp.platform.starter.kafka.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("app.kafka")
data class KafkaSupportProperties(
    val enabled: Boolean = false,
    val topicPrefix: String = "olymp",
)

