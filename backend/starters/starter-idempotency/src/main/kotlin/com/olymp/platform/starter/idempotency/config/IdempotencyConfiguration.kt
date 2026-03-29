package com.olymp.platform.starter.idempotency.config

import com.olymp.platform.starter.idempotency.store.IdempotencyStore
import com.olymp.platform.starter.idempotency.store.InMemoryIdempotencyStore
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(IdempotencyProperties::class)
class IdempotencyConfiguration {
    @Bean
    @ConditionalOnMissingBean(IdempotencyStore::class)
    fun inMemoryIdempotencyStore(): IdempotencyStore = InMemoryIdempotencyStore()
}
