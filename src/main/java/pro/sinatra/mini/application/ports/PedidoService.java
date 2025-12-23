package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.PedidoDTO;

import java.util.List;

@Service
public interface PedidoService {

     List<PedidoDTO> findAll();

     PedidoDTO findById(Long id);

     PedidoDTO save(PedidoDTO pedido);

     void deleteById(Long id);
}
