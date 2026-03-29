plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
}

kotlin {
    sourceSets.named("main") {
        kotlin.srcDir("src/generated/kotlin")
    }
}

dependencies {
    api("org.springframework.boot:spring-boot-starter-validation")
}
