package pro.sinatra.mini.infrastructure.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pro.sinatra.mini.application.dto.TotalDiarioDTO;
import pro.sinatra.mini.application.ports.repository.PedidoRepositorioPort;
import pro.sinatra.mini.domain.model.Pedido;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PedidoRepositoryAdapter implements PedidoRepositorioPort {

    private final JPAPedidoRepository pedidoRepository;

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

    }

    @Override
    public List<LocalDateTime> buscaVendasDoIntervaloPorLoja(String nomeLoja, LocalDateTime inicioPeriodo, LocalDateTime fimPeriodo) {
        return pedidoRepository.buscaVendasDoIntervaloPorLoja(nomeLoja,inicioPeriodo, fimPeriodo );
    }

    @Override
    public Optional<Pedido> buscaDiaComMenorValorDeVendasPorLoja(String nomeLoja, LocalDateTime inicioPeriodo, LocalDateTime fimPeriodo) {
        return pedidoRepository.buscaDiaComMenorValorDeVendasPorLoja(nomeLoja, inicioPeriodo, fimPeriodo);
    }

    @Override
    public List<TotalDiarioDTO> buscaTotalDiarioPorLojaEPeriodo(String nomeLoja, LocalDateTime inicioPeriodo, LocalDateTime fimPeriodo) {
        return pedidoRepository.buscaTotalDiarioPorLojaEPeriodo(nomeLoja, inicioPeriodo, fimPeriodo);
    }
}
