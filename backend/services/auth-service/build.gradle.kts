plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.spring.boot)
}

dependencies {
    implementation(project(":backend:starters:starter-web"))
    implementation(project(":backend:starters:starter-exception"))
    implementation(project(":backend:starters:starter-logging"))
    implementation(project(":backend:starters:starter-request-context"))
    implementation(project(":backend:starters:starter-security"))
    implementation(project(":backend:starters:starter-mapping"))
    implementation(project(":backend:starters:starter-cache"))
    implementation(project(":backend:starters:starter-openapi"))
    implementation(project(":backend:starters:starter-observability"))
    implementation(project(":backend:contracts:contract-auth-api"))
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.cloud:spring-cloud-starter-config")
    implementation("org.springframework.cloud:spring-cloud-starter-netflix-eureka-client")
    implementation(libs.jackson.kotlin)
    implementation(libs.mapstruct)
    kapt(libs.mapstruct.processor)
    testImplementation(project(":backend:starters:starter-test"))
}
