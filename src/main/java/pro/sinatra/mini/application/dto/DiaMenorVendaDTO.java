package pro.sinatra.mini.application.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record DiaMenorVendaDTO(
        Instant data,
        BigDecimal valorVenda
) {
}
