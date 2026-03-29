package com.olymp.platform.starter.seedsupport.config

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(SeedSupportProperties::class)
class SeedSupportConfiguration
