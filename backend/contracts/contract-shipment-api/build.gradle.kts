plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    id("olymp.contract-module")
}

kotlin {
    sourceSets.named("main") {
        kotlin.srcDir("src/generated/kotlin")
    }
}

dependencies {
    api(project(":backend:contracts:contract-common"))
    api("org.springframework.boot:spring-boot-starter-web")
    api("org.springframework.boot:spring-boot-starter-validation")
    api(libs.jackson.kotlin)
    compileOnly(libs.springdoc.webmvc)
}

olympContract {
    specFile.set("src/main/resources/openapi/shipment-api.yaml")
    basePackage.set("com.olymp.platform.contracts.shipment")
}
