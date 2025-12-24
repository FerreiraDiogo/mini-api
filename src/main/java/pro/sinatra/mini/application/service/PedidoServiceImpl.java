package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.ports.PedidoService;
import pro.sinatra.mini.application.ports.repository.PedidoRepositorioPort;
import pro.sinatra.mini.domain.model.Pedido;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepositorioPort pedidoRepository;

    @Override
    public List<Pedido> findAll() {
        return pedidoRepository.findAll();
    }

    @Override
    public Optional<Pedido> findById(Long id) {
        return pedidoRepository.findById(id);
    }

    @Override
    public Pedido save(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @Override
    public void deleteById(Long id) {
        pedidoRepository.deleteById(id);
    }
}