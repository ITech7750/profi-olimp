package com.olymp.platform.contracts.generator

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Sync
import org.gradle.kotlin.dsl.create
import org.gradle.kotlin.dsl.property
import org.gradle.kotlin.dsl.register
import org.openapitools.generator.gradle.plugin.tasks.GenerateTask
import javax.inject.Inject

abstract class OlympContractExtension @Inject constructor(
    objects: ObjectFactory,
) {
    val specFile: Property<String> = objects.property<String>()
    val basePackage: Property<String> = objects.property<String>()
}

class OlympContractModulePlugin : Plugin<Project> {

    override fun apply(project: Project) {
        with(project) {
            val extension = extensions.create<OlympContractExtension>("olympContract")

            val generateServerInterfaces = tasks.register<GenerateTask>("generateServerInterfaces") {
                group = "openapi"
                description = "Generates server interfaces for the contract module."
                generatorName.set("kotlin-spring")
                inputSpec.set(extension.specFile.map { layout.projectDirectory.file(it).asFile.absolutePath })
                outputDir.set(layout.buildDirectory.dir("generated/server").map { it.asFile.absolutePath })
                apiPackage.set(extension.basePackage.map { "$it.server" })
                modelPackage.set(extension.basePackage.map { "$it.model" })
                configOptions.set(
                    mapOf(
                        "interfaceOnly" to "true",
                        "useSpringBoot3" to "true",
                        "skipDefaultInterface" to "true",
                        "useBeanValidation" to "true",
                    ),
                )
            }

            val generateDtoModels = tasks.register<GenerateTask>("generateDtoModels") {
                group = "openapi"
                description = "Generates DTO models for the contract module."
                generatorName.set("kotlin-spring")
                inputSpec.set(extension.specFile.map { layout.projectDirectory.file(it).asFile.absolutePath })
                outputDir.set(layout.buildDirectory.dir("generated/models").map { it.asFile.absolutePath })
                apiPackage.set(extension.basePackage.map { "$it.server" })
                modelPackage.set(extension.basePackage.map { "$it.model" })
                globalProperties.set(
                    mapOf(
                        "models" to "",
                        "supportingFiles" to "",
                        "modelDocs" to "false",
                        "modelTests" to "false",
                        "apis" to "false",
                    ),
                )
                configOptions.set(
                    mapOf(
                        "useSpringBoot3" to "true",
                        "useBeanValidation" to "true",
                    ),
                )
            }

            tasks.register<GenerateTask>("generateApiClient") {
                group = "openapi"
                description = "Generates API client artifacts for the contract module."
                generatorName.set("kotlin")
                inputSpec.set(extension.specFile.map { layout.projectDirectory.file(it).asFile.absolutePath })
                outputDir.set(layout.buildDirectory.dir("generated/client").map { it.asFile.absolutePath })
                packageName.set(extension.basePackage.map { "$it.client" })
                apiPackage.set(extension.basePackage.map { "$it.client.api" })
                modelPackage.set(extension.basePackage.map { "$it.client.model" })
                invokerPackage.set(extension.basePackage.map { "$it.client.invoker" })
                configOptions.set(
                    mapOf(
                        "library" to "jvm-okhttp4",
                        "serializationLibrary" to "jackson",
                        "dateLibrary" to "java8",
                    ),
                )
            }

            val generateTypeScriptClient = tasks.register<GenerateTask>("generateTypeScriptClient") {
                group = "openapi"
                description = "Generates TypeScript client artifacts for the frontend generated-clients package."
                generatorName.set("typescript-fetch")
                inputSpec.set(extension.specFile.map { layout.projectDirectory.file(it).asFile.absolutePath })
                outputDir.set(layout.buildDirectory.dir("generated/frontend-client").map { it.asFile.absolutePath })
                configOptions.set(
                    mapOf(
                        "supportsES6" to "true",
                        "typescriptThreePlus" to "true",
                        "useSingleRequestParameter" to "true",
                    ),
                )
            }

            tasks.register<Sync>("syncGeneratedContracts") {
                group = "openapi"
                description = "Copies generated interfaces and models into the committed generated baseline."
                dependsOn(generateServerInterfaces, generateDtoModels)
                from(layout.buildDirectory.dir("generated/server/src/main/kotlin"))
                from(layout.buildDirectory.dir("generated/models/src/main/kotlin"))
                into(layout.projectDirectory.dir("src/generated/kotlin"))
            }

            tasks.register<Sync>("syncFrontendClient") {
                group = "openapi"
                description = "Copies generated TypeScript artifacts into frontend/packages/generated-clients/src/autogen."
                dependsOn(generateTypeScriptClient)
                from(layout.buildDirectory.dir("generated/frontend-client")) {
                    include("**/*.ts")
                }
                into(rootProject.layout.projectDirectory.dir("frontend/packages/generated-clients/src/autogen/${project.name}"))
            }
        }
    }
}
