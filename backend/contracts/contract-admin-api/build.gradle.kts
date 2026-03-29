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
    api(libs.jackson.kotlin)
}

olympContract {
    specFile.set("src/main/resources/openapi/admin-api.yaml")
    basePackage.set("com.olymp.platform.contracts.admin")
}
