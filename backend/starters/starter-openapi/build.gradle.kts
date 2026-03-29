plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    api(project(":backend:starters:starter-web"))
    api(project(":backend:starters:starter-security"))
    api(libs.springdoc.webmvc)
}
