package pro.sinatra.mini.infrastructure.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ClienteResponse", description = "Representa os dados do cliente retornados pela API")
public record ClienteResponse(
    @Schema(description = "Identificador único do cliente", example = "1")
    Long id,
    @Schema(description = "Nome do cliente", example = "Joao Silva")
    String nome,
    @Schema(description = "E-mail do cliente", example = "joao@example.com")
    String email,
    @Schema(description = "Loja associada ao cliente")
    LojaResponse loja
) {
}
