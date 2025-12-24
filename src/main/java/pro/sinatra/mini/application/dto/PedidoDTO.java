package pro.sinatra.mini.application.dto;

import pro.sinatra.mini.infrastructure.request.ItemPedidoRequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoDTO(
         LocalDateTime dataPedido,
         String status,
         BigDecimal total,
         String metodoPagamento,
         Long lojaId,
         Long clienteId,
         List<ItemPedidoRequest> itens
) {
}
