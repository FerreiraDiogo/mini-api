package pro.sinatra.mini.application.ports.repository;

import pro.sinatra.mini.application.dto.TotalDiarioDTO;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;
import pro.sinatra.mini.domain.model.Pedido;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PedidoRepositorioPort {

    PaginationResult<Pedido> findAll(PaginationRequest pagination);

    Optional<Pedido> findById(Long id);

    Pedido save(Pedido pedido);

    void deleteById(Long id);

    List<LocalDateTime> buscaVendasDoIntervaloPorLoja(String nomeLoja, LocalDateTime inicioPeriodo, LocalDateTime fimPeriodo);

    Optional<Pedido> buscaDiaComMenorValorDeVendasPorLoja(String nomeLoja, LocalDateTime inicioPeriodo, LocalDateTime fimPeriodo);

    List<TotalDiarioDTO> buscaTotalDiarioPorLojaEPeriodo(String nomeLoja, LocalDateTime inicioPeriodo, LocalDateTime fimPeriodo);
}
