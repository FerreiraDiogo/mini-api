package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.domain.model.Pedido;

import java.util.List;
import java.util.Optional;

@Service
public interface PedidoService {

     List<Pedido> findAll();

     Optional<Pedido> findById(Long id);

    Pedido save(Pedido pedido);

     void deleteById(Long id);
}
