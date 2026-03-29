package com.olymp.platform.starter.cache.config

import com.olymp.platform.starter.cache.store.InMemoryValueStoreAdapter
import com.olymp.platform.starter.cache.store.ValueStorePort
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(CacheProperties::class)
class CacheConfiguration {

    @Bean
    @ConditionalOnMissingBean(ValueStorePort::class)
    fun inMemoryValueStore(): ValueStorePort = InMemoryValueStoreAdapter()
}

