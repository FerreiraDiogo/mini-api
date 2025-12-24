package pro.sinatra.mini.domain.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "pedido", indexes = {
        @Index(name = "idx_pedido_dataPedido", columnList = "dataPedido")
})
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Pedido {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;
    private LocalDateTime dataPedido;
    private String status;
    private BigDecimal total;
    private String metodoPagamento;

    @ManyToOne
    @JoinColumn(name = "loja_id")
    private Loja loja;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "pedido")
    private List<ItemPedido> itens;

    public Pedido(LocalDateTime dataPedido, String status, BigDecimal total, String metodoPagamento, Loja loja, Cliente cliente, List<ItemPedido> itens) {
        this.dataPedido = dataPedido;
        this.status = status;
        this.total = total;
        this.metodoPagamento = metodoPagamento;
        this.loja = loja;
        this.cliente = cliente;
        this.itens = associarItensAoPedido(itens);
    }

    private List<ItemPedido> associarItensAoPedido(List<ItemPedido> itens) {
        itens.forEach(i -> i.setPedido(this));
        return itens;
    }

    // comportamentos e regras de negócio podem ser adicionados aqui
}