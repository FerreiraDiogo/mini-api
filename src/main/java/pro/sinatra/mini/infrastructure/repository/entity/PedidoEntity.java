package pro.sinatra.mini.infrastructure.repository.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pedido")
@Data
public class PedidoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dataPedido;
    private String status;
    private BigDecimal total;
    private String metodoPagamento;

    @ManyToOne
    @JoinColumn(name = "loja_id")
    private LojaEntity lojaEntity;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "pedidoEntity")
    private List<ItemPedidoEntity> itens;

    // Getters and Setters
}