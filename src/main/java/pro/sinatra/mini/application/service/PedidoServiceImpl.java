package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.PedidoDTO;
import pro.sinatra.mini.application.mapper.PedidoMapper;
import pro.sinatra.mini.application.ports.PedidoService;
import pro.sinatra.mini.infrastructure.repository.PedidoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper mapper;

    @Override
    public List<PedidoDTO> findAll() {
        return pedidoRepository.findAll().stream().map(mapper::toPedidoDto).toList();
    }

    @Override
    public PedidoDTO findById(Long id) {
        return mapper.toPedidoDto(pedidoRepository.findById(id).orElse(null));
    }

    @Override
    public PedidoDTO save(PedidoDTO pedido) {
        var entidadePedido = mapper.toPedido(pedido);
        return mapper.toPedidoDto(pedidoRepository.save(entidadePedido));
    }

    @Override
    public void deleteById(Long id) {
        pedidoRepository.deleteById(id);
    }
}