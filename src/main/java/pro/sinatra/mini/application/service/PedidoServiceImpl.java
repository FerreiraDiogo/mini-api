package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.ports.PedidoService;
import pro.sinatra.mini.infrastructure.dto.PedidoDTO;
import pro.sinatra.mini.infrastructure.repository.PedidoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;

    @Override
    public ResponseEntity<List<PedidoDTO>> findAll() {
        return pedidoRepository.findAll();
    }

    @Override
    public ResponseEntity<PedidoDTO> findById(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    @Override
    public ResponseEntity<PedidoDTO> save(PedidoDTO pedido) {
        return pedidoRepository.save(pedido);
    }

    @Override
    public void deleteById(Long id) {
        pedidoRepository.deleteById(id);
    }
}