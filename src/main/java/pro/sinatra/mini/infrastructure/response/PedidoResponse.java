package pro.sinatra.mini.infrastructure.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(name = "PedidoResponse", description = "Representa a resposta de um pedido")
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
