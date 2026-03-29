package com.olymp.platform.starter.seedsupport.seed

import com.olymp.platform.starter.seedsupport.config.SeedMode
import com.olymp.platform.starter.seedsupport.config.SeedSupportProperties
import org.slf4j.LoggerFactory
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.core.env.Environment
import org.springframework.stereotype.Component

@Component
@ConditionalOnProperty(prefix = "app.seed", name = ["enabled"], havingValue = "true")
class SeedRunner(
    private val dataSeeds: List<DataSeed>,
    private val properties: SeedSupportProperties,
    private val environment: Environment,
) : ApplicationRunner {
    private val logger = LoggerFactory.getLogger(javaClass)

    override fun run(args: ApplicationArguments) {
        if (!isProfileAllowed()) {
            logger.info("Seed runner пропущен: активные профили не входят в app.seed.run-on-profiles")
            return
        }

        val orderedSeeds = dataSeeds
            .filter { shouldRun(it.mode) }
            .sortedBy(DataSeed::order)

        orderedSeeds.forEach { seed ->
            runCatching {
                logger.info("Запуск seed: {}", seed.key)
                seed.seed()
            }.onFailure { ex ->
                logger.error("Ошибка при выполнении seed {}", seed.key, ex)
                if (properties.failFast) {
                    throw ex
                }
            }
        }
    }

    private fun shouldRun(seedMode: SeedMode): Boolean = when (properties.mode) {
        SeedMode.REFERENCE -> seedMode == SeedMode.REFERENCE
        SeedMode.DEMO -> seedMode == SeedMode.REFERENCE || seedMode == SeedMode.DEMO
        SeedMode.FULL -> true
    }

    private fun isProfileAllowed(): Boolean {
        val activeProfiles = environment.activeProfiles.toSet()
        if (activeProfiles.isEmpty()) {
            return true
        }
        return properties.runOnProfiles.any { it in activeProfiles }
    }
}
