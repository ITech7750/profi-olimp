pluginManagement {
    includeBuild("backend/contracts/contract-generator")
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "olymp-platform-kit"

include(
    "backend:services:auth-service",
    "backend:services:gateway-service",
    "backend:services:config-server",
    "backend:services:discovery-service",
    "backend:services:core-service",
    "backend:starters:starter-web",
    "backend:starters:starter-exception",
    "backend:starters:starter-logging",
    "backend:starters:starter-request-context",
    "backend:starters:starter-security",
    "backend:starters:starter-auth-model",
    "backend:starters:starter-db",
    "backend:starters:starter-jpa",
    "backend:starters:starter-crud-jpa",
    "backend:starters:starter-validation",
    "backend:starters:starter-idempotency",
    "backend:starters:starter-locking",
    "backend:starters:starter-file-storage",
    "backend:starters:starter-seed-support",
    "backend:starters:starter-mapping",
    "backend:starters:starter-openapi",
    "backend:starters:starter-contract-client",
    "backend:starters:starter-cqrs",
    "backend:starters:starter-kafka",
    "backend:starters:starter-cache",
    "backend:starters:starter-test",
    "backend:starters:starter-observability",
    "backend:contracts:contract-common",
    "backend:contracts:contract-auth-api",
    "backend:contracts:contract-core-api",
    "backend:contracts:contract-admin-api",
    "backend:contracts:contract-shipment-api",
)
