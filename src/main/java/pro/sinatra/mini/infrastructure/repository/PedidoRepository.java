package pro.sinatra.mini.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pro.sinatra.mini.application.dto.TotalDiarioDTO;
import pro.sinatra.mini.infrastructure.repository.entity.PedidoEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<PedidoEntity, Long> {
    //Queries não levam em consideração o status dos pedidos.

    @Query("SELECT p.dataPedido FROM PedidoEntity p WHERE p.lojaEntity.nome = :nomeLoja AND p.dataPedido BETWEEN :start AND :end ORDER BY p.dataPedido ASC")
    List<LocalDateTime> buscaVendasDoIntervaloPorLoja(@Param("nomeLoja") String nomeLoja,
                                                      @Param("start") LocalDateTime start,
                                                      @Param("end") LocalDateTime end);

    @Query("SELECT p FROM PedidoEntity p WHERE p.lojaEntity.nome = :nomeLoja AND p.dataPedido BETWEEN :inicioPeriodo AND :fimPeriodo ORDER BY p.total ASC LIMIT 1")
    Optional<PedidoEntity> buscaDiaComMenorValorDeVendasPorLoja(String nomeLoja, LocalDateTime inicioPeriodo, LocalDateTime fimPeriodo);


    @Query("SELECT new pro.sinatra.mini.application.dto.TotalDiarioDTO( p.dataPedido , SUM(p.total)) " +
            "FROM PedidoEntity p " +
            "WHERE p.lojaEntity.nome = :nomeLoja AND p.dataPedido BETWEEN :start AND :end " +
            "GROUP BY  p.dataPedido " +
            "ORDER BY  p.dataPedido ASC")
    List<TotalDiarioDTO> findDailyTotalsByLojaBetween(@Param("nomeLoja") String nomeLoja,
                                                      @Param("start") LocalDateTime start,
                                                      @Param("end") LocalDateTime end);
}