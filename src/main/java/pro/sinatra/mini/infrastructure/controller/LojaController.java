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
import pro.sinatra.mini.application.ports.LojaService;
import pro.sinatra.mini.domain.model.Loja;
import pro.sinatra.mini.infrastructure.mapper.LojaMapper;
import pro.sinatra.mini.infrastructure.request.LojaRequest;
import pro.sinatra.mini.infrastructure.response.LojaResponse;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/lojas")
@RequiredArgsConstructor
@Tag(name = "Lojas", description = "Operações relacionadas a lojas")
public class LojaController {

    private final LojaService lojaService;
    private final LojaMapper lojaMapper;

    @GetMapping
    @Operation(summary = "Listar lojas paginadas", description = "Retorna uma lista paginada de lojas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista paginada de lojas retornada com sucesso", useReturnTypeSchema = true),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    public ResponseEntity<PaginationResult<LojaResponse>> findAll(@ParameterObject @PageableDefault(size = 20) Pageable pageable) {

        PaginationRequest paginationRequest = PaginationUtils.obterPaginationRequest(pageable);
        PaginationResult<Loja> result = lojaService.findAll(paginationRequest);
        List<LojaResponse> content = result.content().stream().map(lojaMapper::toLojaResponse).collect(Collectors.toList());
        PaginationResult<LojaResponse> response = new PaginationResult<>(content, result.totalElements(), result.page(), result.size(), result.totalPages());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar loja por ID", description = "Retorna os dados da loja identificada pelo ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Loja encontrada", useReturnTypeSchema = true),
            @ApiResponse(responseCode = "404", description = "Loja não encontrada")
    })
    public ResponseEntity<LojaResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(lojaMapper.toLojaResponse(lojaService.findById(id).orElse(null)));
    }

    @PostMapping
    @Operation(summary = "Criar uma nova loja", description = "Recebe os dados da loja no corpo e retorna a loja criada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Loja criada com sucesso", useReturnTypeSchema = true)
    })
    public ResponseEntity<LojaResponse> save(@RequestBody LojaRequest request) {
        return ResponseEntity.ok(lojaMapper.toLojaResponse(lojaService.save(lojaMapper.toLoja(request))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover loja por ID", description = "Remove a loja identificada pelo ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Loja removida com sucesso"),
            @ApiResponse(responseCode = "404", description = "Loja não encontrada")
    })
    public void deleteById(@PathVariable Long id) {
        lojaService.deleteById(id);
    }
}