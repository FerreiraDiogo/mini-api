package pro.sinatra.mini.infrastructure.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import pro.sinatra.mini.application.dto.TotalDiarioDTO;
import pro.sinatra.mini.application.ports.repository.PedidoRepositorioPort;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;
import pro.sinatra.mini.domain.model.Pedido;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PedidoRepositoryAdapter implements PedidoRepositorioPort {

    private final JPAPedidoRepository pedidoRepository;

    @Override
    public PaginationResult<Pedido> findAll(PaginationRequest pagination) {
        int page = Math.max(0, pagination.page());
        int size = Math.max(1, pagination.size());

        Pageable pageable;
        if (pagination.sortBy() != null && !pagination.sortBy().isBlank()) {
            Sort.Direction dir = Sort.Direction.ASC;
            if (pagination.direction() != null && pagination.direction().equalsIgnoreCase("desc")) {
                dir = Sort.Direction.DESC;
            }
            Sort sort = Sort.by(dir, pagination.sortBy());
            pageable = PageRequest.of(page, size, sort);
        } else {
            pageable = PageRequest.of(page, size);
        }

        Page<Pedido> result = pedidoRepository.findAll(pageable);
        return new PaginationResult<>(result.getContent(), result.getTotalElements(), result.getNumber(), result.getSize(), result.getTotalPages());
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
