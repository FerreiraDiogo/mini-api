package pro.sinatra.mini.infrastructure.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(name = "PedidoRequest", description = "Representa uma solicitação de pedido")
public record PedidoRequest(
         @Schema(description = "Data e hora do pedido", example = "2025-01-01T10:00:00")
         LocalDateTime dataPedido,
         @Schema(description = "Status do pedido", example = "PENDENTE")
         String status,
         @Schema(description = "Valor total do pedido", example = "100.00")
         BigDecimal total,
         @Schema(description = "Método de pagamento", example = "PIX")
         String metodoPagamento,
         @Schema(description = "Loja onde o pedido foi realizado")
         LojaRequest loja,
         @Schema(description = "Dados do cliente")
         ClienteRequest cliente,
         @Schema(description = "Lista de itens do pedido")
         List<ItemPedidoRequest> itens
) {
}
