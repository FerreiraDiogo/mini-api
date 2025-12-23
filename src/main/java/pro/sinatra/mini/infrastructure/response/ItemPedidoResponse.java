package pro.sinatra.mini.infrastructure.response;

import java.math.BigDecimal;

public record ItemPedidoResponse(
        Long id,
        String descricaoProduto,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal totalItem,
        PedidoResponse pedido
) {
}
