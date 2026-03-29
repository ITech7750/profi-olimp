plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    api(project(":backend:contracts:contract-common"))
    api("org.springframework.boot:spring-boot-starter-web")
    api("org.springframework.boot:spring-boot-starter-validation")
    api("org.springframework.data:spring-data-commons")
    api("org.springframework:spring-tx")
    api(libs.jackson.kotlin)
    api("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
}
