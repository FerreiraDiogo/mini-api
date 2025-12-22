package pro.sinatra.mini.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.sinatra.mini.domain.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}