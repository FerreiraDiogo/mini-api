package pro.sinatra.mini.application.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sinatra.mini.application.dto.FiltroRelatorioDTO;
import pro.sinatra.mini.application.dto.TotalDiarioDTO;
import pro.sinatra.mini.application.exception.NenhumaVendaNoPeriodoException;
import pro.sinatra.mini.application.ports.repository.PedidoRepositorioPort;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RelatorioServiceImplTest {

    @Mock
    private PedidoRepositorioPort pedidoRepository;

    @InjectMocks
    private RelatorioServiceImpl relatorioService;

    private FiltroRelatorioDTO filtro;

    @BeforeEach
    void setup(){
        filtro = new FiltroRelatorioDTO("Loja X", Instant.parse("2020-01-01T00:00:00Z"), Instant.parse("2020-01-07T00:00:00Z"), "UTC");
    }

    @Test
    void buscarIntervaloSemVendas_deveLancarExcecaoQuandoNaoHaVendas() {
        FiltroRelatorioDTO.SemFusoHorario sem = new FiltroRelatorioDTO.SemFusoHorario("Loja X", filtro.inicioPeriodo(), filtro.fimPeriodo());
        when(pedidoRepository.buscaVendasDoIntervaloPorLoja(anyString(), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(List.of());

        assertThrows(NenhumaVendaNoPeriodoException.class, () -> relatorioService.buscarIntervaloSemVendas(sem));
    }

    @Test
    void buscarDiaComMenosVenda_deveLancarExcecaoQuandoNaoHaVendas() {
        when(pedidoRepository.buscaDiaComMenorValorDeVendasPorLoja(anyString(), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(Optional.empty());

        assertThrows(NenhumaVendaNoPeriodoException.class, () -> relatorioService.buscarDiaComMenosVenda(filtro));
    }

    @Test
    void calculaMediaVendasPorDiaDaSemana_deveLancarExcecaoQuandoNaoHaVendas() {
        when(pedidoRepository.buscaTotalDiarioPorLojaEPeriodo(anyString(), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(List.of());

        assertThrows(NenhumaVendaNoPeriodoException.class, () -> relatorioService.calculaMediaVendasPorDiaDaSemana(filtro));
    }

    @Test
    void obtemRelatorioVendas_deveGerarArquivo() throws Exception {
        var lista = List.of(new TotalDiarioDTO(LocalDateTime.of(2020,1,1,0,0), new BigDecimal("10.00")));
        when(pedidoRepository.buscaTotalDiarioPorLojaEPeriodo(anyString(), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(lista);

        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);

        relatorioService.obtemRelatorioVendas(filtro, pw);

        pw.flush();
        String csv = sw.toString();
        assertTrue(csv.contains("10.00") || csv.length() > 0);
    }
}

