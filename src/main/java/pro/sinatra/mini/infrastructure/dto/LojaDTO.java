package pro.sinatra.mini.infrastructure.dto;

import java.time.LocalDate;

public record LojaDTO(
    Long id,
    String nome,
    LocalDate dataCriacao
) {
}
