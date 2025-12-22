package pro.sinatra.mini.application.ports;

import org.springframework.http.ResponseEntity;
import pro.sinatra.mini.infrastructure.dto.PedidoDTO;

import java.util.List;

public interface PedidoService {

     ResponseEntity<List<PedidoDTO>> findAll();

     ResponseEntity<PedidoDTO> findById(Long id);

     ResponseEntity<PedidoDTO> save(PedidoDTO pedido);

     void deleteById(Long id);
}
