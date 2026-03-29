package com.olymp.platform.starter.locking.simple

import java.time.Duration

interface LockingPort {
    fun <T> withLock(
        lockKey: String,
        timeout: Duration = Duration.ofSeconds(5),
        action: () -> T,
    ): T
}
