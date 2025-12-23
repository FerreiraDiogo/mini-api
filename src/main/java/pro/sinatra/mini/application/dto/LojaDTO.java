package pro.sinatra.mini.application.dto;

import java.time.LocalDate;

public record LojaDTO(
    Long id,
    String nome,
    LocalDate dataCriacao
) {
}
