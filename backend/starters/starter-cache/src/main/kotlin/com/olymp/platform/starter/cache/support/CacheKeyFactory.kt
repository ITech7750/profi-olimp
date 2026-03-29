package com.olymp.platform.starter.cache.support

object CacheKeyFactory {
    fun refreshToken(username: String): String = "refresh-token:$username"
    fun throttling(username: String): String = "throttle:$username"
}

