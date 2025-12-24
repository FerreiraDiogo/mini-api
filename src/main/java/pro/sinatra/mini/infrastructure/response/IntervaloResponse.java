package pro.sinatra.mini.infrastructure.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "IntervaloResponse", description = "Intervalo de tempo")
public record IntervaloResponse(
        @Schema(description = "Início do intervalo", example = "2025-01-01T00:00:00Z")
        Instant inicioIntervalo,
        @Schema(description = "Fim do intervalo", example = "2025-01-07T23:59:59Z")
        Instant fimIntervalo
) {
}
