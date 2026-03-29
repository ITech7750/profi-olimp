plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    api("org.springframework.boot:spring-boot-starter-data-redis")
    api(libs.jackson.kotlin)
}

