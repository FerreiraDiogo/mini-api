package pro.sinatra.mini.application.dto;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

public record FiltroRelatorioDTO(
        String nomeLoja,
        Instant inicioPeriodo,
        Instant fimPeriodo,
        String fusoHorario


) {

    public LocalDateTime obtemDataComFusoHorarioFornecido(Instant instante) {
        return LocalDateTime.ofInstant(instante, ZoneId.of(fusoHorario));
    }

    public record SemFusoHorario( String nomeLoja,
                                  Instant inicioPeriodo,
                                  Instant fimPeriodo){

        public LocalDateTime obtemDataSemFusoHorario(Instant instante) {
            return LocalDateTime.ofInstant(instante, ZoneId.systemDefault());
        }
    }
}
