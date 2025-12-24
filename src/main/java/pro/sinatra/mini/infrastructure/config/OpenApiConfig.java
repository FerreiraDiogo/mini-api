package pro.sinatra.mini.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ProblemDetail;

import static org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON_VALUE;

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

    @Bean
    public OpenApiCustomizer globalExceptionsOpenApiCustomizer() {
        return openApi -> {
            openApi.getPaths().values().forEach(
                    pathItem -> pathItem.readOperationsMap().forEach(
                            (httpMethod,operation) -> {addErrorResponse(operation);}));
        };
    }

    private void addErrorResponse(Operation operation) {
        operation.getResponses().forEach((status, apiResponse) -> {;
           if(!status.startsWith("2")){
               apiResponse.setContent(
                       new Content().addMediaType(APPLICATION_PROBLEM_JSON_VALUE,
                               new MediaType().schema(addErrorDetails(status))));
           }
        });
    }

    private Schema<?> addErrorDetails(String status) {
        return new Schema<ProblemDetail>().name("ProblemDetails").description("Mensagem de erro padronizada")
                .type("object").$anchor("ProblemDetails")
                .addProperty("title",new Schema<String>().type("string").example("Nenhuma venda encontrada no período"))
                .addProperty("status",new Schema<Integer>().type("int").format("int32").example("404"))
                .addProperty("detail",new Schema<String>().type("string").example("nenhuma venda foi registrada entre 2024-01-01 e 2024-01-31"))
                .addProperty("timestamp",new Schema<String>().type("string").example("2024-01-01T12:00:00Z"))
                .addProperty("path",new Schema<String>().type("URI").format("URI").example("/docs"));
    }
}
