package pro.sinatra.mini.application.ports.repository;

import pro.sinatra.mini.domain.model.Pedido;

import java.util.List;
import java.util.Optional;

public interface PedidoRepositorioPort {

    List<Pedido> findAll();

    Optional<Pedido> findById(Long id);

    Pedido save(Pedido pedido);

    void deleteById(Long id);

}
