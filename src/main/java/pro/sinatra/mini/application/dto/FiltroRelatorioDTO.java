package pro.sinatra.mini.application.dto;

import java.time.Instant;
import java.time.ZoneId;

public record FiltroRelatorioDTO(
        String nomeLoja,
        Instant inicioPeriodo,
        Instant fimPeriodo,
        ZoneId fusoHorario
) {
    public record SemFusoHorario( String nomeLoja,
                                  Instant inicioPeriodo,
                                  Instant fimPeriodo){}
}
