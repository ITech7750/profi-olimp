package com.olymp.platform.auth.auth.infrastructure.adapter

import com.olymp.platform.auth.auth.domain.port.RefreshTokenPort
import com.olymp.platform.starter.cache.store.ValueStorePort
import com.olymp.platform.starter.cache.support.CacheKeyFactory
import org.springframework.stereotype.Component
import java.time.Duration

@Component
class RefreshTokenAdapter(
    private val valueStorePort: ValueStorePort,
) : RefreshTokenPort {
    override fun saveRefreshToken(
        username: String,
        token: String,
        ttl: Duration,
    ) {
        valueStorePort.put(CacheKeyFactory.refreshToken(username), token, ttl)
    }

    override fun findRefreshToken(username: String): String? = valueStorePort.get(CacheKeyFactory.refreshToken(username))
}

