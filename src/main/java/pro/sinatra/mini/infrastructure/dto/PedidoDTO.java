package pro.sinatra.mini.infrastructure.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import pro.sinatra.mini.domain.entity.Cliente;
import pro.sinatra.mini.domain.entity.ItemPedido;
import pro.sinatra.mini.domain.entity.Loja;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoDTO(
         Long id,
         LocalDateTime dataPedido,
         String status,
         BigDecimal total,
         String metodoPagamento,
         Loja loja,
         Cliente cliente,
         List<ItemPedidoDTO> itens
) {
}
