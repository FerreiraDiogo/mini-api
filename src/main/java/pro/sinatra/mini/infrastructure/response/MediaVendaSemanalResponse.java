package pro.sinatra.mini.infrastructure.response;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public record MediaVendaSemanalResponse(
        List<Map<String, BigDecimal>> mediaVendasDiariasAgregadasPorSemana
) {
}
