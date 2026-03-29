package com.olymp.platform.starter.web.request

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.web.servlet.FilterRegistrationBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.Ordered

@Configuration
@EnableConfigurationProperties(RequestIdProperties::class)
class RequestIdConfiguration {

    @Bean
    fun requestIdFilterRegistration(
        requestIdProperties: RequestIdProperties,
    ): FilterRegistrationBean<RequestIdFilter> = FilterRegistrationBean(RequestIdFilter(requestIdProperties)).apply {
        order = Ordered.HIGHEST_PRECEDENCE
    }
}

