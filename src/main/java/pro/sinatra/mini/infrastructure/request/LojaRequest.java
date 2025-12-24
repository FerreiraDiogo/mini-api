package pro.sinatra.mini.infrastructure.request;

import java.time.LocalDate;

public record LojaRequest(
    String nome,
    LocalDate dataCriacao
) {
}
