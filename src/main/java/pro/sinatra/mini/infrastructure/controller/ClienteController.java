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
import pro.sinatra.mini.application.ports.ClienteService;
import pro.sinatra.mini.domain.model.Cliente;
import pro.sinatra.mini.infrastructure.mapper.ClienteMapper;
import pro.sinatra.mini.infrastructure.request.ClienteRequest;
import pro.sinatra.mini.infrastructure.response.ClienteResponse;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "Operações relacionadas a clientes")
public class ClienteController {

    private final ClienteService clienteService;
    private final ClienteMapper mapper;

    @GetMapping
    @Operation(
            summary = "Listar clientes paginados",
            description = "Retorna uma lista paginada de clientes. Use parâmetros de paginação (page, size) para navegar."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista paginada de clientes retornada com sucesso", useReturnTypeSchema = true),
            @ApiResponse(responseCode = "400", description = "Parâmetros de paginação inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    public ResponseEntity<PaginationResult<ClienteResponse>> findAll(@ParameterObject @PageableDefault(size = 20) Pageable pageable) {


        PaginationRequest paginationRequest = PaginationUtils.obterPaginationRequest(pageable);
        PaginationResult<Cliente> result = clienteService.findAll(paginationRequest);
        List<ClienteResponse> content = result.content().stream().map(mapper::toClienteResponse).collect(Collectors.toList());
        PaginationResult<ClienteResponse> response = new PaginationResult<>(content, result.totalElements(), result.page(), result.size(), result.totalPages());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar cliente por ID",
            description = "Retorna os dados do cliente identificado pelo ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado", useReturnTypeSchema = true),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<ClienteResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toClienteResponse(clienteService.findById(id).orElse(null)));
    }

    @PostMapping
    @Operation(
            summary = "Criar um novo cliente",
            description = "Recebe os dados do cliente no corpo da requisição e retorna o cliente criado com ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente criado com sucesso", useReturnTypeSchema = true)
    })
    public ResponseEntity<ClienteResponse> save(@RequestBody ClienteRequest request) {
        return ResponseEntity.ok(mapper.toClienteResponse(clienteService.save(mapper.toClienteDTO(request))));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Remover cliente por ID",
            description = "Remove o cliente identificado pelo ID. Retorna 200 se a remoção for bem sucedida."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente removido com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public void deleteById(@PathVariable Long id) {
        clienteService.deleteById(id);
    }
}