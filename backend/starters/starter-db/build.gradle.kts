plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.kotlin.jpa)
}

dependencies {
    api(project(":backend:starters:starter-security"))
    api("org.springframework.boot:spring-boot-starter-data-jpa")
}
