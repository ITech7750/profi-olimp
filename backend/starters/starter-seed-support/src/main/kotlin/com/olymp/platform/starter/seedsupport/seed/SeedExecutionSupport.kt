
/*package com.olymp.platform.starter.seedsupport.seed

import org.slf4j.LoggerFactory
import org.springframework.transaction.annotation.Transactional

object SeedExecutionSupport {
    private val logger = LoggerFactory.getLogger(javaClass)

    @Transactional
    fun repeatable(
        seedKey: String,
        block: () -> Unit,
    ) {
        logger.info("Выполнение repeatable seed {}", seedKey)
        block()
    }
}
*/