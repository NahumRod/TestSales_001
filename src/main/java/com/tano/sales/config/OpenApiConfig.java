package com.tano.sales.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

  // El codigo actual no aplica autenticacion (sin dependencia ni filtro de
  // seguridad); el esquema queda declarado en el contrato para que
  // consumidores y SDKs lo implementen desde aqui, sin cambiar el
  // comportamiento verificado por el golden master.
  @Bean
  public OpenAPI customOpenAPI() {
    return new OpenAPI()
        .info(
            new Info()
                .title("Sales API")
                .version("v1")
                .description(
                    "Contrato publicado como /v1. La aplicacion actual no aplica"
                        + " autenticacion; bearerAuth se declara en securitySchemes."))
        .components(
            new Components()
                .addSecuritySchemes(
                    "bearerAuth",
                    new SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")));
  }
}
