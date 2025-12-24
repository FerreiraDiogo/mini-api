package pro.sinatra.mini.infrastructure.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Schema(name = "MediaVendaSemanalResponse", description = "Média de vendas semanais agregadas")
public record MediaVendaSemanalResponse(
        @Schema(description = "Lista com agregações semanais de média de vendas")
        List<Map<String, BigDecimal>> mediaVendasDiariasAgregadasPorSemana
) {
}
