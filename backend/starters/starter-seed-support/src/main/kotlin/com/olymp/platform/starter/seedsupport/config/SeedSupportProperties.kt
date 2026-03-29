package com.olymp.platform.starter.seedsupport.config

import org.springframework.boot.context.properties.ConfigurationProperties

enum class SeedMode {
    REFERENCE,
    DEMO,
    FULL,
}

@ConfigurationProperties("app.seed")
data class SeedSupportProperties(
    val enabled: Boolean = false,
    val mode: SeedMode = SeedMode.DEMO,
    val failFast: Boolean = true,
    val runOnProfiles: Set<String> = setOf("standalone", "platform", "showcase"),
)
