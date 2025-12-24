package pro.sinatra.mini.infrastructure.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(name = "LojaRequest", description = "Payload para criação/atualização de loja")
public record LojaRequest(
    @Schema(description = "Nome da loja", example = "Loja A")
    String nome,
    @Schema(description = "Data de criação da loja", example = "2020-01-01")
    LocalDate dataCriacao
) {
}
