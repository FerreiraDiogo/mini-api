package pro.sinatra.mini.application.dto;

import java.math.BigDecimal;

public record ItemPedidoDTO(
        String descricaoProduto,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal totalItem
) {
}
