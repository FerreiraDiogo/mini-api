package pro.sinatra.mini.application.service;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.DiaMenorVendaDTO;
import pro.sinatra.mini.application.dto.FiltroRelatorioDTO;
import pro.sinatra.mini.application.dto.IntervaloDTO;
import pro.sinatra.mini.application.dto.MediaVendaSemanalDTO;
import pro.sinatra.mini.application.ports.RelatorioService;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class RelatorioServiceImpl implements RelatorioService {

    @Override
    public IntervaloDTO buscarIntervaloSemVendas(FiltroRelatorioDTO.SemFusoHorario filtro) {
        return new IntervaloDTO(Instant.now(), Instant.now());
    }

    @Override
    public DiaMenorVendaDTO buscarDiaComMenosVenda(FiltroRelatorioDTO filtroRelatorioRequest) {
        return new DiaMenorVendaDTO("SEGUNDA_FEIRA", 0.0);
    }

    @Override
    public MediaVendaSemanalDTO calculaMediaVendasPorDiaDaSemana(FiltroRelatorioDTO filtroRelatorioRequest) {
        var vendasPorDia = Map.of(
            "SEGUNDA_FEIRA", BigDecimal.ONE,
            "TERCA_FEIRA", BigDecimal.ONE,
            "QUARTA_FEIRA", BigDecimal.ONE,
            "QUINTA_FEIRA", BigDecimal.ONE,
            "SEXTA_FEIRA", BigDecimal.ONE,
            "SABADO", BigDecimal.ONE,
            "DOMINGO", BigDecimal.ONE
        );

        return new MediaVendaSemanalDTO(List.of(vendasPorDia));
    }
}
