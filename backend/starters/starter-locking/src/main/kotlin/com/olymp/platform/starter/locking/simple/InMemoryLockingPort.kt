package com.olymp.platform.starter.locking.simple

import com.olymp.platform.starter.web.error.ConflictException
import org.springframework.stereotype.Component
import java.time.Duration
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.concurrent.locks.ReentrantLock

@Component
class InMemoryLockingPort : LockingPort {
    private val lockRegistry = ConcurrentHashMap<String, ReentrantLock>()

    override fun <T> withLock(
        lockKey: String,
        timeout: Duration,
        action: () -> T,
    ): T {
        val lock = lockRegistry.computeIfAbsent(lockKey) { ReentrantLock() }
        val acquired = lock.tryLock(timeout.toMillis(), TimeUnit.MILLISECONDS)

        if (!acquired) {
            throw ConflictException(
                message = "Ресурс уже занят конкурентной операцией",
                details = mapOf("lockKey" to lockKey),
            )
        }

        try {
            return action()
        } finally {
            lock.unlock()
            if (!lock.hasQueuedThreads()) {
                lockRegistry.remove(lockKey, lock)
            }
        }
    }
}
