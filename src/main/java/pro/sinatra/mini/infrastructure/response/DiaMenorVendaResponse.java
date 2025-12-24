package pro.sinatra.mini.infrastructure.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;

@Schema(name = "DiaMenorVendaResponse", description = "Dia com menor venda e seu valor")
public record DiaMenorVendaResponse(
        @Schema(description = "Data do dia", example = "2025-01-01T00:00:00Z")
        Instant data,
        @Schema(description = "Valor total de vendas no dia", example = "100.50")
        BigDecimal valorVenda
) {
}
