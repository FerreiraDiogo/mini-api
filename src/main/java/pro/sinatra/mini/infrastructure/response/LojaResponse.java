package pro.sinatra.mini.infrastructure.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(name = "LojaResponse", description = "Representa os dados da loja retornados pela API")
public record LojaResponse(
    @Schema(description = "Identificador único da loja", example = "1")
    Long id,
    @Schema(description = "Nome da loja", example = "Loja A")
    String nome,
    @Schema(description = "Data de criação da loja", example = "2020-01-01")
    LocalDate dataCriacao
) {
}
