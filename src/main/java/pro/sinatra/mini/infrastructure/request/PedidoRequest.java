package pro.sinatra.mini.infrastructure.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(name = "PedidoRequest", description = "Representa uma solicitação de pedido")
public record PedidoRequest(
         LocalDateTime dataPedido,
         String status,
         BigDecimal total,
         String metodoPagamento,
         LojaRequest loja,
         ClienteRequest cliente,
         List<ItemPedidoRequest> itens
) {
}
