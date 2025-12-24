package pro.sinatra.mini.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sinatra Mini API")
                        .version("1.0")
                        .description("API documentation para o projeto Sinatra Mini - endpoints de Pedidos, Clientes, Lojas e Relatórios")
                        .contact(new Contact().name("Equipe Sinatra").email("infra@sinatra.pro"))
                );
    }
}

