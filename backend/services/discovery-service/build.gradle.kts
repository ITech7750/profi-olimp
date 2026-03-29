plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.spring.boot)
}

dependencies {
    implementation(project(":backend:starters:starter-logging"))
    implementation(project(":backend:starters:starter-request-context"))
    implementation(project(":backend:starters:starter-observability"))
    implementation("org.springframework.cloud:spring-cloud-starter-netflix-eureka-server")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation(libs.jackson.kotlin)
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
