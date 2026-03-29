plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    api(project(":backend:starters:starter-jpa"))
    api(project(":backend:starters:starter-exception"))
    api("org.springframework.boot:spring-boot-starter-data-jpa")
}
