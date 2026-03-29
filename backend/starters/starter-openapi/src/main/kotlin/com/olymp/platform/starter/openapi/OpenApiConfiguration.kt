package com.olymp.platform.starter.openapi

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.security.SecurityRequirement
import io.swagger.v3.oas.models.security.SecurityScheme
import org.springdoc.core.customizers.OpenApiCustomizer
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(OpenApiProperties::class)
class OpenApiConfiguration {

    @Bean
    fun platformOpenApi(
        openApiProperties: OpenApiProperties,
    ): OpenAPI = OpenAPI()
        .info(
            Info()
                .title(openApiProperties.title)
                .description(openApiProperties.description)
                .version(openApiProperties.version),
        )
        .components(
            Components()
                .addSecuritySchemes(
                    "bearer-jwt",
                    SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT"),
                ),
        )
        .addSecurityItem(SecurityRequirement().addList("bearer-jwt"))

    @Bean
    fun commonErrorResponsesCustomizer(): OpenApiCustomizer = OpenApiCustomizer { openApi ->
        openApi.paths?.values?.forEach { pathItem ->
            pathItem.readOperations().forEach { operation ->
                operation.responses.addApiResponse("400", io.swagger.v3.oas.models.responses.ApiResponse().description("Bad Request"))
                operation.responses.addApiResponse("401", io.swagger.v3.oas.models.responses.ApiResponse().description("Unauthorized"))
                operation.responses.addApiResponse("404", io.swagger.v3.oas.models.responses.ApiResponse().description("Not Found"))
                operation.responses.addApiResponse("409", io.swagger.v3.oas.models.responses.ApiResponse().description("Conflict"))
            }
        }
    }
}

