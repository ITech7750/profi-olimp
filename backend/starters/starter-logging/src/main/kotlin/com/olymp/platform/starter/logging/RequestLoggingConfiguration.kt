package com.olymp.platform.starter.logging

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.web.servlet.FilterRegistrationBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.Ordered

@Configuration
@EnableConfigurationProperties(LoggingProperties::class)
class RequestLoggingConfiguration {

    @Bean
    fun requestLoggingFilterRegistration(
        loggingProperties: LoggingProperties,
    ): FilterRegistrationBean<RequestLoggingFilter> = FilterRegistrationBean(RequestLoggingFilter(loggingProperties)).apply {
        order = Ordered.HIGHEST_PRECEDENCE + 10
    }
}

