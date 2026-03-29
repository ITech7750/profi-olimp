package com.olymp.platform.starter.cache.store

import java.time.Duration

interface ValueStorePort {
    fun put(
        key: String,
        value: String,
        ttl: Duration,
    )

    fun get(key: String): String?

    fun delete(key: String)
}

