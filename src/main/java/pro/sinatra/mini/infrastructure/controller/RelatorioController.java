package pro.sinatra.mini.infrastructure.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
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
@Tag(name = "Relatorios", description = "Operações relacionadas a relatórios de vendas")
public class RelatorioController {

    private final RelatorioService relatorioService;
    private final RelatorioMapper mapper;

    @GetMapping("/intervalo-sem-vendas")
    @Operation(summary = "Buscar intervalo sem vendas", description = "Retorna um intervalo de datas em que não houve vendas de acordo com o filtro")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Intervalo encontrado", useReturnTypeSchema = true),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno", content = @Content)
    })
    public ResponseEntity<IntervaloResponse> buscarIntervaloSemVendas( @ParameterObject FiltroRelatorioRequest.SemFusoHorario request) {
        var response = mapper.toIntervaloResponse(
                relatorioService.buscarIntervaloSemVendas(mapper.toFiltroRelatorioDTOSemFusoHorario(request))
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dia-menor-venda")
    @Operation(summary = "Buscar dia com menor venda", description = "Retorna o dia com menor venda para o período informado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Dia encontrado", useReturnTypeSchema = true),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno", content = @Content)
    })
    public ResponseEntity<DiaMenorVendaResponse> buscarDiaComMenosVenda(@ParameterObject FiltroRelatorioRequest request) {
        var response = mapper.toDiaMenorVendaResponse(relatorioService.buscarDiaComMenosVenda(mapper.toFiltroRelatorioDTO(request)));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/media-vendas-dia-semana")
    @Operation(summary = "Calcular média de vendas por dia da semana", description = "Retorna agregação da média de vendas por dia da semana")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Média calculada", useReturnTypeSchema = true),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno", content = @Content)
    })
    public ResponseEntity<MediaVendaSemanalResponse> calculaMediaVendasPorDiaDaSemana(@ParameterObject FiltroRelatorioRequest request) {
        var response = mapper.toMediaVendaSemanalResponse(relatorioService.calculaMediaVendasPorDiaDaSemana(mapper.toFiltroRelatorioDTO(request)));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/vendas/csv")
    @Operation(summary = "Obter relatório de vendas em CSV", description = "Retorna um arquivo CSV com as vendas que atendem ao filtro fornecido")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "CSV retornado com sucesso", content = @Content(mediaType = "text/csv", schema = @Schema(type = "string", format = "binary"))),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno", content = @Content)
    })
    public void obtemRelatorioVendas(HttpServletResponse response, @ParameterObject FiltroRelatorioRequest request)  {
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
