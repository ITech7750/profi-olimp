package com.olymp.platform.core

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.boot.autoconfigure.domain.EntityScan
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@SpringBootApplication(
    scanBasePackages = [
        "com.olymp.platform.starter",
        "com.olymp.platform.core.shipment",
    ],
)
@ConfigurationPropertiesScan("com.olymp.platform")
@EntityScan(
    basePackages = [
        "com.olymp.platform.core.shipment",
    ],
)
@EnableJpaRepositories(
    basePackages = [
        "com.olymp.platform.core.shipment",
    ],
)
class CoreServiceApplication

fun main(args: Array<String>) {
    runApplication<CoreServiceApplication>(*args)
}
