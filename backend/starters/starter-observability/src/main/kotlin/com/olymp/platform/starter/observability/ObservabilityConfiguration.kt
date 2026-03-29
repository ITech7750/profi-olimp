package com.olymp.platform.starter.observability

import org.springframework.boot.actuate.info.InfoContributor
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(ObservabilityProperties::class)
class ObservabilityConfiguration {

    @Bean
    fun platformInfoContributor(
        observabilityProperties: ObservabilityProperties,
    ): InfoContributor = InfoContributor { builder ->
        builder.withDetail("platformService", observabilityProperties.serviceName)
    }
}

