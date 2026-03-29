package com.olymp.platform.starter.locking.optimistic

import com.olymp.platform.starter.web.error.ConflictException
import jakarta.persistence.OptimisticLockException
import org.springframework.orm.ObjectOptimisticLockingFailureException

object OptimisticLockingSupport {
    fun <T> run(action: () -> T): T = try {
        action()
    } catch (ex: ObjectOptimisticLockingFailureException) {
        throw ConflictException(
            message = "Объект был изменен конкурентным запросом",
            details = mapOf("lockType" to "OPTIMISTIC"),
        )
    } catch (ex: OptimisticLockException) {
        throw ConflictException(
            message = "Не удалось применить optimistic lock",
            details = mapOf("lockType" to "OPTIMISTIC"),
        )
    }
}
