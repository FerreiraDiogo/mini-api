package pro.sinatra.mini.infrastructure.response;

import java.time.Instant;

public record IntervaloResponse(
        Instant inicioIntervalo,
        Instant fimIntervalo
) {
}
