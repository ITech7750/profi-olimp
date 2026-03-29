plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    api(project(":backend:starters:starter-request-context"))
    api("org.springframework.boot:spring-boot-starter-web")
    api("org.slf4j:slf4j-api")
}

