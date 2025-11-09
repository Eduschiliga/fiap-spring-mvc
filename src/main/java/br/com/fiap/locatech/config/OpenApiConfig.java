package br.com.fiap.locatech.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition
public class OpenApiConfig {

    @Bean
    public OpenAPI locaTech() {
        return new OpenAPI()
                .info(
                        new io.swagger.v3.oas.models.info.Info()
                                .title("Loca Tech API")
                                .description("Projeto desenvolvido durente o curso de Spring MVC - FIAP")
                                .version("v1.0.0")
                                .license(new License().name("Apache 2.0").url("https://github.com/Eduschiliga"))
                );
    }
}
