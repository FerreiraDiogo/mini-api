package pro.sinatra.mini.infrastructure.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.sinatra.mini.application.ports.RelatorioService;
import pro.sinatra.mini.infrastructure.mapper.RelatorioMapper;
import pro.sinatra.mini.infrastructure.request.FiltroRelatorioRequest;
import pro.sinatra.mini.infrastructure.response.DiaMenorVendaResponse;
import pro.sinatra.mini.infrastructure.response.IntervaloResponse;
import pro.sinatra.mini.infrastructure.response.MediaVendaSemanalResponse;

import java.io.PrintWriter;

@RestController
@RequestMapping("/relatorios")
@RequiredArgsConstructor
public class RelatorioController {

    private final RelatorioService relatorioService;
    private final RelatorioMapper mapper;

    @GetMapping("/intervalo-sem-vendas")
    public ResponseEntity<IntervaloResponse> buscarIntervaloSemVendas( FiltroRelatorioRequest.SemFusoHorario request) {
        var response = mapper.toIntervaloResponse(
                relatorioService.buscarIntervaloSemVendas(mapper.toFiltroRelatorioDTOSemFusoHorario(request))
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dia-menor-venda")
    public ResponseEntity<DiaMenorVendaResponse> buscarDiaComMenosVenda( FiltroRelatorioRequest request) {
        var response = mapper.toDiaMenorVendaResponse(relatorioService.buscarDiaComMenosVenda(mapper.toFiltroRelatorioDTO(request)));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/media-vendas-dia-semana")
    public ResponseEntity<MediaVendaSemanalResponse> calculaMediaVendasPorDiaDaSemana( FiltroRelatorioRequest request) {
        var response = mapper.toMediaVendaSemanalResponse(relatorioService.calculaMediaVendasPorDiaDaSemana(mapper.toFiltroRelatorioDTO(request)));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/vendas/csv")
    public void obtemRelatorioVendas(HttpServletResponse response, FiltroRelatorioRequest request)  {
        response.setContentType("text/csv");
        String headerValue = "attachment; filename=vendas.csv";
        response.setHeader("Content-Disposition", headerValue);

        try (PrintWriter writer = response.getWriter()){
            relatorioService.obtemRelatorioVendas(mapper.toFiltroRelatorioDTO(request), writer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
