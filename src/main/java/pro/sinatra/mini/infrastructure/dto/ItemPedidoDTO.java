package pro.sinatra.mini.infrastructure.dto;

import java.math.BigDecimal;

public record ItemPedidoDTO(
        Long id,
        String descricaoProduto,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal totalItem,
        PedidoDTO pedido
) {
}
