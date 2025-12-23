package pro.sinatra.mini.infrastructure.response;

import java.time.LocalDate;

public record LojaResponse(
    Long id,
    String nome,
    LocalDate dataCriacao
) {
}
