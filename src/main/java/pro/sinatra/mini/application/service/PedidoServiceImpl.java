package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.mapper.PedidoMapper;
import pro.sinatra.mini.application.ports.PedidoService;
import pro.sinatra.mini.infrastructure.dto.PedidoDTO;
import pro.sinatra.mini.infrastructure.repository.PedidoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper mapper;

    @Override
    public ResponseEntity<List<PedidoDTO>> findAll() {
        return ResponseEntity.ok(pedidoRepository.findAll().stream().map(mapper::toPedidoDto).toList());
    }

    @Override
    public ResponseEntity<PedidoDTO> findById(Long id) {
        return ResponseEntity.ok(mapper.toPedidoDto(pedidoRepository.findById(id).orElse(null)));
    }

    @Override
    public ResponseEntity<PedidoDTO> save(PedidoDTO pedido) {
        var entidadePedido = mapper.toPedido(pedido);
        return ResponseEntity.ok(mapper.toPedidoDto(pedidoRepository.save(entidadePedido)));
    }

    @Override
    public void deleteById(Long id) {
        pedidoRepository.deleteById(id);
    }
}