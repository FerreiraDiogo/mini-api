package pro.sinatra.mini.infrastructure.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "FiltroRelatorioRequest", description = "Filtro utilizado para consultas de relatórios de vendas")
public record FiltroRelatorioRequest(
        @Schema(description = "Nome da loja",  example = "Loja A")
        String nomeLoja,
        @Schema(description = "Início do período ", example = "2025-01-01T00:00:00Z")
        Instant inicioPeriodo,
        @Schema(description = "Fim do período ", example = "2025-01-07T23:59:59Z")
        Instant fimPeriodo,
        @Schema(description = "Fuso horário para interpretação das datas", example = "America/Sao_Paulo", type = "string")
        String fusoHorario
) {

    @Schema(name = "FiltroRelatorioRequestSemFusoHorario", description = "Versão do filtro sem o campo de fuso horário")
    public record SemFusoHorario(
            @Schema(description = "Nome da loja ", example = "Loja A")
            String nomeLoja,
            @Schema(description = "Início do período ", example = "2025-01-01T00:00:00Z")
            Instant inicioPeriodo,
            @Schema(description = "Fim do período", example = "2025-01-07T23:59:59Z")
            Instant fimPeriodo) {
    }

}
