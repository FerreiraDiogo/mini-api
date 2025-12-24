package pro.sinatra.mini.infrastructure.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoRequest(
         Long id,
         LocalDateTime dataPedido,
         String status,
         BigDecimal total,
         String metodoPagamento,
         LojaRequest loja,
         ClienteRequest cliente,
         List<ItemPedidoRequest> itens
) {
}
