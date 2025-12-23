package pro.sinatra.mini.application.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public record MediaVendaSemanalDTO(
        List<Map<String, BigDecimal>> mediaVendasDiariasAgregadasPorSemana
) {
}
