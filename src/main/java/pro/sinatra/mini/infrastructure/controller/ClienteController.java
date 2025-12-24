package pro.sinatra.mini.infrastructure.controller;

import lombok.RequiredArgsConstructor;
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
public class ClienteController {

    private final ClienteService clienteService;
    private final ClienteMapper mapper;

    @GetMapping
    public ResponseEntity<PaginationResult<ClienteResponse>> findAll(@PageableDefault(size = 20) Pageable pageable) {


        PaginationRequest paginationRequest = PaginationUtils.obterPaginationRequest(pageable);
        PaginationResult<Cliente> result = clienteService.findAll(paginationRequest);
        List<ClienteResponse> content = result.content().stream().map(mapper::toClienteResponse).collect(Collectors.toList());
        PaginationResult<ClienteResponse> response = new PaginationResult<>(content, result.totalElements(), result.page(), result.size(), result.totalPages());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toClienteResponse(clienteService.findById(id).orElse(null)));
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> save(@RequestBody ClienteRequest request) {
        return ResponseEntity.ok(mapper.toClienteResponse(clienteService.save(mapper.toCliente(request))));
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        clienteService.deleteById(id);
    }
}