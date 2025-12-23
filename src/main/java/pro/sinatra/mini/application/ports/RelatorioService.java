package pro.sinatra.mini.application.ports;

import pro.sinatra.mini.application.dto.DiaMenorVendaDTO;
import pro.sinatra.mini.application.dto.FiltroRelatorioDTO;
import pro.sinatra.mini.application.dto.IntervaloDTO;
import pro.sinatra.mini.application.dto.MediaVendaSemanalDTO;

import java.io.PrintWriter;


public interface RelatorioService {

    IntervaloDTO buscarIntervaloSemVendas(FiltroRelatorioDTO.SemFusoHorario filtro);
    DiaMenorVendaDTO buscarDiaComMenosVenda(FiltroRelatorioDTO filtroRelatorioRequest);
    MediaVendaSemanalDTO calculaMediaVendasPorDiaDaSemana(FiltroRelatorioDTO filtroRelatorioRequest);

    void obtemRelatorioVendas(FiltroRelatorioDTO filtroRelatorioRequest, PrintWriter writer) throws Exception;
}
