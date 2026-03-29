package com.olymp.platform.starter.contractclient

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.client.SimpleClientHttpRequestFactory
import org.springframework.web.client.RestClient
import org.springframework.web.reactive.function.client.WebClient

@Configuration
@EnableConfigurationProperties(ContractClientProperties::class)
class ContractClientConfiguration {

    @Bean
    fun contractRestClientBuilder(
        contractClientProperties: ContractClientProperties,
    ): RestClient.Builder = RestClient.builder().requestFactory(
        SimpleClientHttpRequestFactory().apply {
            setConnectTimeout(contractClientProperties.connectTimeout)
            setReadTimeout(contractClientProperties.readTimeout)
        },
    )

    @Bean
    fun contractWebClientBuilder(): WebClient.Builder = WebClient.builder()
}

