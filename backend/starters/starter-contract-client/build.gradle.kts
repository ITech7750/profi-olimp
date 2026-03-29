plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    api("org.springframework:spring-web")
    api("org.springframework.boot:spring-boot-starter-webflux")
    api(libs.jackson.kotlin)
}

