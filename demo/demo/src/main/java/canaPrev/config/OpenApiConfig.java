package canaPrev.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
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
                        .title("API - Acompanhamento de Cana")
                        .version("1.0")
                        .description("API para cadastro de setores, talhões e medições do porte da cana"))
                .externalDocs(new ExternalDocumentation()
                        .description("Documentação"));
    }
}