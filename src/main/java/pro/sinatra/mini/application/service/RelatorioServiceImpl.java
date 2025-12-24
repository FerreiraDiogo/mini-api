package pro.sinatra.mini.application.service;

import com.opencsv.CSVWriter;
import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.DiaMenorVendaDTO;
import pro.sinatra.mini.application.dto.FiltroRelatorioDTO;
import pro.sinatra.mini.application.dto.IntervaloDTO;
import pro.sinatra.mini.application.dto.MediaVendaSemanalDTO;
import pro.sinatra.mini.application.dto.TotalDiarioDTO;
import pro.sinatra.mini.application.ports.RelatorioService;
import pro.sinatra.mini.infrastructure.repository.JPAPedidoRepository;

import java.io.PrintWriter;
import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RelatorioServiceImpl implements RelatorioService {

    private final JPAPedidoRepository JPAPedidoRepository;

    @Override
    public IntervaloDTO buscarIntervaloSemVendas(FiltroRelatorioDTO.SemFusoHorario filtro) {
        var inicioPeriodo = LocalDateTime.ofInstant(filtro.inicioPeriodo(),
                ZoneId.systemDefault());
        var fimPeriodo = LocalDateTime.ofInstant(filtro.fimPeriodo(),
                ZoneId.systemDefault());
        var vendasDoPeriodo = JPAPedidoRepository.buscaVendasDoIntervaloPorLoja(filtro.nomeLoja(),inicioPeriodo, fimPeriodo );

        //TODO: lancar excecao se nao houver vendas no periodo

        List<LocalDateTime> datas = new ArrayList<>(vendasDoPeriodo);
        datas.add(inicioPeriodo);
        datas.add(fimPeriodo);

        datas.sort(Comparator.naturalOrder());

        LocalDateTime inicioPeriodoSemVendas = null;
        LocalDateTime fimPeriodoSemVendas = null;
        Duration maiorDuracao = Duration.ZERO;

        for (int i = 0; i < datas.size() - 1; i++) {
            LocalDateTime dataAtual = datas.get(i);
            LocalDateTime proximaData = datas.get(i + 1);

            Duration duracaoSemVendas = Duration.between(dataAtual, proximaData);
            if (duracaoSemVendas.compareTo(maiorDuracao) > 0) {
                maiorDuracao = duracaoSemVendas;
                inicioPeriodoSemVendas = dataAtual;
                fimPeriodoSemVendas = proximaData;
            }
        }


        return new IntervaloDTO(inicioPeriodoSemVendas.toInstant(ZoneOffset.UTC),
                fimPeriodoSemVendas.toInstant(ZoneOffset.UTC));
    }

    @Override
    public DiaMenorVendaDTO buscarDiaComMenosVenda(FiltroRelatorioDTO filtroRelatorioRequest) {
        var inicioPeriodo = LocalDateTime.ofInstant(filtroRelatorioRequest.inicioPeriodo(),
                filtroRelatorioRequest.fusoHorario());
        var fimPeriodo = LocalDateTime.ofInstant(filtroRelatorioRequest.fimPeriodo(),
                filtroRelatorioRequest.fusoHorario());
        var pedidoOpt = JPAPedidoRepository.buscaDiaComMenorValorDeVendasPorLoja(
                filtroRelatorioRequest.nomeLoja(), inicioPeriodo, fimPeriodo);
        if(pedidoOpt.isEmpty()){
            throw new RuntimeException("Nenhuma venda encontrada no período informado.");
            //TODO: lançar exceção personalizada caso não encontre vendas no período
        }
        return pedidoOpt.map(p ->
                new DiaMenorVendaDTO(p.getDataPedido().toInstant(ZoneOffset.UTC)
                        , p.getTotal())).get() ;
    }

    @Override
    public MediaVendaSemanalDTO calculaMediaVendasPorDiaDaSemana(FiltroRelatorioDTO filtroRelatorioRequest) {

        var inicioPeriodo = LocalDateTime.ofInstant(filtroRelatorioRequest.inicioPeriodo(),
                filtroRelatorioRequest.fusoHorario());
        var fimPeriodo = LocalDateTime.ofInstant(filtroRelatorioRequest.fimPeriodo(),
                filtroRelatorioRequest.fusoHorario());
        var totaisDiarios = JPAPedidoRepository.findDailyTotalsByLojaBetween(
                filtroRelatorioRequest.nomeLoja(), inicioPeriodo, fimPeriodo);

        if(totaisDiarios.isEmpty()){
            throw new RuntimeException("Nenhuma venda encontrada no período informado.");
        }

        var diariosPorSemana = totaisDiarios.stream().collect(Collectors.groupingBy(td -> td.data().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))));
        var listaDeDiariosPorSemana = diariosPorSemana.values().stream().toList();
        List<Map<String, BigDecimal>> vendasAgrupadasPorSemana = new ArrayList<>();
        for(List<TotalDiarioDTO> l : listaDeDiariosPorSemana){
            var vendaConvertida = l.stream().collect(Collectors.toMap(t -> t.data().toLocalDate().toString() +"-"+ t.data().getDayOfWeek(), TotalDiarioDTO::total));
            vendasAgrupadasPorSemana.add(new TreeMap<>(vendaConvertida));
        }

        return new MediaVendaSemanalDTO(vendasAgrupadasPorSemana);
    }

    @Override
    public void obtemRelatorioVendas(FiltroRelatorioDTO filtroRelatorioRequest, PrintWriter writer) throws Exception {
        var inicioPeriodo = LocalDateTime.ofInstant(filtroRelatorioRequest.inicioPeriodo(),
                filtroRelatorioRequest.fusoHorario());
        var fimPeriodo = LocalDateTime.ofInstant(filtroRelatorioRequest.fimPeriodo(),
                filtroRelatorioRequest.fusoHorario());
        var totaisDiarios = JPAPedidoRepository.findDailyTotalsByLojaBetween(
                filtroRelatorioRequest.nomeLoja(), inicioPeriodo, fimPeriodo);

            StatefulBeanToCsv<TotalDiarioDTO> beanToCsv = new StatefulBeanToCsvBuilder<TotalDiarioDTO>(writer)
                    .withQuotechar('\"')
                    .withSeparator(CSVWriter.DEFAULT_SEPARATOR).build();
            beanToCsv.write(totaisDiarios);

    }
}
