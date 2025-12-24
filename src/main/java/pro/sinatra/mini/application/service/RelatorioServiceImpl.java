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
import pro.sinatra.mini.application.exception.NenhumaVendaNoPeriodoException;
import pro.sinatra.mini.application.ports.RelatorioService;
import pro.sinatra.mini.application.ports.repository.PedidoRepositorioPort;

import java.io.PrintWriter;
import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import static java.math.BigDecimal.ONE;

@Service
@RequiredArgsConstructor
public class RelatorioServiceImpl implements RelatorioService {

    public static final String MENSAGEM_NENHUMA_VENDA = "Nenhuma venda encontrada no período informado.";
    private final PedidoRepositorioPort pedidoRepository;

    @Override
    public IntervaloDTO buscarIntervaloSemVendas(FiltroRelatorioDTO.SemFusoHorario filtro) {
        var inicioPeriodo = filtro.obtemDataSemFusoHorario(filtro.inicioPeriodo());
        var fimPeriodo = filtro.obtemDataSemFusoHorario(filtro.fimPeriodo());
        var datasDasVendas = pedidoRepository.buscaVendasDoIntervaloPorLoja(filtro.nomeLoja(),inicioPeriodo, fimPeriodo );

       if(datasDasVendas.isEmpty()){
           throw new NenhumaVendaNoPeriodoException(MENSAGEM_NENHUMA_VENDA);
       }

       if(datasDasVendas.size() == ONE.intValue()) {
           return new IntervaloDTO(datasDasVendas.get(0).toInstant(ZoneOffset.UTC),
                   fimPeriodo.toInstant(ZoneOffset.UTC));
       }

        List<LocalDateTime> datas = new ArrayList<>(datasDasVendas);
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
    public DiaMenorVendaDTO buscarDiaComMenosVenda(FiltroRelatorioDTO filtro) {
        var inicioPeriodo = filtro.obtemDataComFusoHorarioFornecido(filtro.inicioPeriodo());
        var fimPeriodo = filtro.obtemDataComFusoHorarioFornecido(filtro.fimPeriodo());
        var pedidoOpt = pedidoRepository.buscaDiaComMenorValorDeVendasPorLoja(
                filtro.nomeLoja(), inicioPeriodo, fimPeriodo);

        if(pedidoOpt.isEmpty()){
            throw new NenhumaVendaNoPeriodoException(MENSAGEM_NENHUMA_VENDA);
        }

        return pedidoOpt.map(p ->
                new DiaMenorVendaDTO(p.getDataPedido().toInstant(ZoneOffset.UTC),
                        p.getTotal())).get() ;
    }



    @Override
    public MediaVendaSemanalDTO calculaMediaVendasPorDiaDaSemana(FiltroRelatorioDTO filtro) {

        var inicioPeriodo = filtro.obtemDataComFusoHorarioFornecido(filtro.inicioPeriodo());
        var fimPeriodo = filtro.obtemDataComFusoHorarioFornecido(filtro.fimPeriodo());
        var totaisDiarios = pedidoRepository.buscaTotalDiarioPorLojaEPeriodo(
                filtro.nomeLoja(), inicioPeriodo, fimPeriodo);

        if(totaisDiarios.isEmpty()){
            throw new NenhumaVendaNoPeriodoException(MENSAGEM_NENHUMA_VENDA);
        }

        var diariosPorSemana = totaisDiarios
                .stream()
                .collect(Collectors.groupingBy(td -> td.data().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))));

        var listaDeDiariosPorSemana = diariosPorSemana.values().stream().toList();

        List<Map<String, BigDecimal>> vendasAgrupadasPorSemana = new ArrayList<>();

        for(List<TotalDiarioDTO> l : listaDeDiariosPorSemana){
            var vendaConvertida = l.stream()
                    .collect(Collectors.toMap(TotalDiarioDTO::obtemDataFormatada, TotalDiarioDTO::total));

            vendasAgrupadasPorSemana.add(new TreeMap<>(vendaConvertida));
        }

        return new MediaVendaSemanalDTO(vendasAgrupadasPorSemana);
    }

    @Override
    public void obtemRelatorioVendas(FiltroRelatorioDTO filtro, PrintWriter writer) throws Exception {
        var inicioPeriodo = filtro.obtemDataComFusoHorarioFornecido(filtro.inicioPeriodo());
        var fimPeriodo = filtro.obtemDataComFusoHorarioFornecido(filtro.fimPeriodo());

        var totaisDiarios = pedidoRepository.buscaTotalDiarioPorLojaEPeriodo(
                filtro.nomeLoja(), inicioPeriodo, fimPeriodo);

        if(totaisDiarios.isEmpty()){
            throw new NenhumaVendaNoPeriodoException(MENSAGEM_NENHUMA_VENDA);
        }

            StatefulBeanToCsv<TotalDiarioDTO> beanToCsv = new StatefulBeanToCsvBuilder<TotalDiarioDTO>(writer)
                    .withQuotechar('\"')
                    .withSeparator(CSVWriter.DEFAULT_SEPARATOR).build();
            beanToCsv.write(totaisDiarios);

    }
}
