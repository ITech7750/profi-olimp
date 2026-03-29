plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    api(project(":backend:starters:starter-cqrs"))
    api("org.springframework.kafka:spring-kafka")
    api(libs.jackson.kotlin)
}
