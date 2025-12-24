package pro.sinatra.mini.infrastructure.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ClienteRequest", description = "Payload para criação/atualização de cliente")
public record ClienteRequest(
    @Schema(description = "Nome do cliente", example = "Joao Silva")
    String nome,
    @Schema(description = "E-mail do cliente", example = "joao@example.com")
    String email,
    @Schema(description = "Loja associada ao cliente")
    LojaRequest loja
) {
}
