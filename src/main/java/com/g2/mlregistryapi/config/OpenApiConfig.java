package com.g2.mlregistryapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.ObjectSchema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.HeaderParameter;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI openApi() {
        return new OpenAPI().info(new Info().title("ML Registry API").version("2.0")
                .description("""
                        Registre de modèles de Machine Learning.

                        **Version** : `/v1/...` ou `/v2/...`, ou bien l'en-tête `X-API-Version` sur `/models`, `/users`...
                        **Format** : `Accept` avec JSON, XML ou CSV. **Langue** : `Accept-Language` ou `?lang=`.
                        **Cache** : `ETag`, `Last-Modified`, `Cache-Control`. **Compression** : gzip ou deflate."""));
    }

    @Bean
    public GroupedOpenApi v2() {
        return GroupedOpenApi.builder().group("v2").pathsToMatch("/v2/**", "/v2")
                .addOperationCustomizer(languageHeader()).addOperationCustomizer(errors()).build();
    }

    @Bean
    public GroupedOpenApi v1() {
        return GroupedOpenApi.builder().group("v1").pathsToExclude("/v2/**", "/v2", "/debug/**")
                .addOperationCustomizer(errors()).build();
    }

    private OperationCustomizer languageHeader() {
        return (operation, method) -> operation.addParametersItem(new HeaderParameter()
                .name("Accept-Language").description("Langue des messages et format des dates")
                .schema(new StringSchema().example("fr;q=0.9, en;q=0.5")));
    }

    // Les erreurs ont toujours la même forme : un code stable et un message traduit
    private OperationCustomizer errors() {
        return (operation, method) -> {
            var schema = new ObjectSchema()
                    .addProperty("error", new StringSchema().example("PARAMS_NOT_VALID"))
                    .addProperty("message", new StringSchema().example("Un paramètre de la requête est invalide"));
            var content = new Content().addMediaType("application/json", new MediaType().schema(schema));
            operation.getResponses().addApiResponse("400",
                    new ApiResponse().description("Paramètre ou corps invalide").content(content));
            if (operation.getParameters() != null
                    && operation.getParameters().stream().anyMatch(p -> "path".equals(p.getIn()))) {
                operation.getResponses().addApiResponse("404",
                        new ApiResponse().description("Ressource introuvable").content(content));
            }
            return operation;
        };
    }
}
