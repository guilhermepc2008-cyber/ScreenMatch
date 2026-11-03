package br.com.modelos.ScreenMatch.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ScreenMatch - API")
                        .description("API para gerenciamento de séries, permitindo listar, buscar, cadastrar, atualizar e remover séries e seus episódios.")
                        .version("1.0.0"));
    }
}