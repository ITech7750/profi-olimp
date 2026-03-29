plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    api(project(":backend:starters:starter-security"))
    api(project(":backend:starters:starter-request-context"))
    api("org.springframework.boot:spring-boot-starter-test")
    api("org.testcontainers:junit-jupiter")
    api("org.testcontainers:postgresql")
    api("org.testcontainers:testcontainers")
    api("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
}
