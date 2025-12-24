package pro.sinatra.mini.infrastructure.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
         Long id,
         LocalDateTime dataPedido,
         String status,
         BigDecimal total,
         String metodoPagamento,
         LojaResponse loja,
         ClienteResponse cliente,
         List<ItemPedidoResponse> itens
) {
}
