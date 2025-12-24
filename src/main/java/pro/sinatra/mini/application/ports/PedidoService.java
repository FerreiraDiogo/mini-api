package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.PedidoDTO;
import pro.sinatra.mini.domain.model.Pedido;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;

import java.util.Optional;

@Service
public interface PedidoService {

    PaginationResult<Pedido> findAll(PaginationRequest pagination);

    Optional<Pedido> findById(Long id);

    Pedido save(PedidoDTO pedido);

    void deleteById(Long id);
}
