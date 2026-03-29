package com.olymp.platform.starter.cache.store

import java.time.Duration
import java.time.Instant
import java.util.concurrent.ConcurrentHashMap

class InMemoryValueStoreAdapter : ValueStorePort {
    private val values = ConcurrentHashMap<String, Pair<String, Instant>>()

    override fun put(
        key: String,
        value: String,
        ttl: Duration,
    ) {
        values[key] = value to Instant.now().plus(ttl)
    }

    override fun get(key: String): String? {
        val (value, expiresAt) = values[key] ?: return null
        if (expiresAt.isBefore(Instant.now())) {
            values.remove(key)
            return null
        }
        return value
    }

    override fun delete(key: String) {
        values.remove(key)
    }
}

