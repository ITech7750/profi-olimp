package com.olymp.platform.starter.cache.store

import com.olymp.platform.starter.cache.config.CacheProperties
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Component
import java.time.Duration

@Component
@ConditionalOnProperty(prefix = "app.cache.redis", name = ["enabled"], havingValue = "true")
class RedisValueStoreAdapter(
    private val stringRedisTemplate: StringRedisTemplate,
    private val cacheProperties: CacheProperties,
) : ValueStorePort {
    override fun put(
        key: String,
        value: String,
        ttl: Duration,
    ) {
        stringRedisTemplate.opsForValue().set(namespaced(key), value, ttl)
    }

    override fun get(key: String): String? = stringRedisTemplate.opsForValue().get(namespaced(key))

    override fun delete(key: String) {
        stringRedisTemplate.delete(namespaced(key))
    }

    private fun namespaced(key: String): String = "${cacheProperties.prefix}:$key"
}

