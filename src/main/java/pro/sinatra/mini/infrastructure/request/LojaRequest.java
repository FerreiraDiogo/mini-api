package pro.sinatra.mini.infrastructure.request;

import java.time.LocalDate;

public record LojaRequest(
    Long id,
    String nome,
    LocalDate dataCriacao
) {
}
