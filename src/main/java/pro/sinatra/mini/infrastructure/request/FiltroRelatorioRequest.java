package pro.sinatra.mini.infrastructure.request;

import java.time.Instant;
import java.time.ZoneId;

public record FiltroRelatorioRequest(
        String nomeLoja,
        Instant inicioPeriodo,
        Instant fimPeriodo,
        ZoneId fusoHorario
) {

    public record SemFusoHorario( String nomeLoja,
                                  Instant inicioPeriodo,
                                  Instant fimPeriodo){}



}
