plugins {
    `kotlin-dsl`
    `java-gradle-plugin`
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    implementation("org.openapitools:openapi-generator-gradle-plugin:7.18.0")
}

gradlePlugin {
    plugins {
        create("olympContractModule") {
            id = "olymp.contract-module"
            implementationClass = "com.olymp.platform.contracts.generator.OlympContractModulePlugin"
        }
    }
}
