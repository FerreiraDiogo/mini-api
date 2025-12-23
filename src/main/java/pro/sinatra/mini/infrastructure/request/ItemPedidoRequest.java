package pro.sinatra.mini.infrastructure.request;

import java.math.BigDecimal;

public record ItemPedidoRequest(
        Long id,
        String descricaoProduto,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal totalItem,
        PedidoRequest pedido
) {
}
