package pro.sinatra.mini.application.dto;

import java.time.Instant;

public record IntervaloDTO(
        Instant inicioIntervalo,
        Instant fimIntervalo
) {
}
