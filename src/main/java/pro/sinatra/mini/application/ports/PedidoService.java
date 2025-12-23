package pro.sinatra.mini.application.ports;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.infrastructure.dto.PedidoDTO;

import java.util.List;

@Service
public interface PedidoService {

     ResponseEntity<List<PedidoDTO>> findAll();

     ResponseEntity<PedidoDTO> findById(Long id);

     ResponseEntity<PedidoDTO> save(PedidoDTO pedido);

     void deleteById(Long id);
}
