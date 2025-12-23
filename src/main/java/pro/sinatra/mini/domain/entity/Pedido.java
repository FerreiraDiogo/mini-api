package pro.sinatra.mini.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    private Long id;
    private LocalDateTime dataPedido;
    private String status;
    private BigDecimal total;
    private String metodoPagamento;
    private Loja loja;
    private Cliente cliente;
    private List<ItemPedido> itens;

    // comportamentos e regras de negócio podem ser adicionados aqui
}