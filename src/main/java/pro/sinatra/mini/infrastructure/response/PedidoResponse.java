package pro.sinatra.mini.infrastructure.response;

import pro.sinatra.mini.domain.entity.Cliente;
import pro.sinatra.mini.domain.entity.Loja;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
         Long id,
         LocalDateTime dataPedido,
         String status,
         BigDecimal total,
         String metodoPagamento,
         Loja loja,
         Cliente cliente,
         List<ItemPedidoResponse> itens
) {
}
