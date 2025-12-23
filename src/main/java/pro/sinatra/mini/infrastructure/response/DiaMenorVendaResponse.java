package pro.sinatra.mini.infrastructure.response;

import java.math.BigDecimal;
import java.time.Instant;

public record DiaMenorVendaResponse(
        Instant data,
        BigDecimal valorVenda
) {
}
