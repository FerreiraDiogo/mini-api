package pro.sinatra.mini.infrastructure.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;
import pro.sinatra.mini.application.ports.PedidoService;
import pro.sinatra.mini.domain.model.Pedido;
import pro.sinatra.mini.infrastructure.mapper.PedidoMapper;
import pro.sinatra.mini.infrastructure.request.PedidoRequest;
import pro.sinatra.mini.infrastructure.response.PedidoResponse;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
@Tag(name = "Pedidos", description = "Operações relacionadas a pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final PedidoMapper pedidoMapper;

    @GetMapping
    @Operation(
            summary = "Listar pedidos paginados",
            description = "Retorna uma lista paginada de pedidos. Use parâmetros de paginação (page, size) para navegar."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista paginada de pedidos retornada com sucesso", useReturnTypeSchema = true),
            @ApiResponse(responseCode = "400", description = "Parâmetros de paginação inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    public ResponseEntity<PaginationResult<PedidoResponse>> findAll(@ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        PaginationRequest paginationRequest = PaginationUtils.obterPaginationRequest(pageable);

        PaginationResult<Pedido> result = pedidoService.findAll(paginationRequest);
        List<PedidoResponse> content = result.content().stream().map(pedidoMapper::toPedidoResponse).collect(Collectors.toList());
        PaginationResult<PedidoResponse> response = new PaginationResult<>(content, result.totalElements(), result.page(), result.size(), result.totalPages());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar pedido por ID",
            description = "Retorna os dados do pedido identificado pelo ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Pedido encontrado",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "404", description = "Pedido não encontrado")
            }
    )
    public ResponseEntity<PedidoResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoMapper.toPedidoResponse(pedidoService.findById(id).orElse(null)));
    }

    @PostMapping
    @Operation(
            summary = "Criar um novo pedido",
            description = "Recebe os dados do pedido no corpo da requisição e retorna o pedido criado com ID.")
    @ApiResponse(responseCode = "200", description = "Pedido criado com sucesso", useReturnTypeSchema = true)
    public ResponseEntity<PedidoResponse> save(@RequestBody PedidoRequest request) {
        return ResponseEntity.ok(pedidoMapper.toPedidoResponse(pedidoService.save(pedidoMapper.toPedidoDTO(request))));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Remover pedido por ID",
            description = "Remove o pedido identificado pelo ID. Retorna 200 se a remoção for bem sucedida.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Pedido removido com sucesso"),
                    @ApiResponse(responseCode = "404", description = "Pedido não encontrado")
            }
    )
    public void deleteById(@PathVariable Long id) {
        pedidoService.deleteById(id);
    }
}