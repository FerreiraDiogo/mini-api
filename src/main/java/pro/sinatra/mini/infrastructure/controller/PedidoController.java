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
public class PedidoController {

    private final PedidoService pedidoService;
    private final PedidoMapper pedidoMapper;

    @GetMapping
    public ResponseEntity<PaginationResult<PedidoResponse>> findAll(@PageableDefault(size = 20) Pageable pageable) {
        PaginationRequest paginationRequest = PaginationUtils.obterPaginationRequest(pageable);

        PaginationResult<Pedido> result = pedidoService.findAll(paginationRequest);
        List<PedidoResponse> content = result.content().stream().map(pedidoMapper::toPedidoResponse).collect(Collectors.toList());
        PaginationResult<PedidoResponse> response = new PaginationResult<>(content, result.totalElements(), result.page(), result.size(), result.totalPages());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoMapper.toPedidoResponse(pedidoService.findById(id).orElse(null)));
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> save(@RequestBody PedidoRequest request) {
        return ResponseEntity.ok(pedidoMapper.toPedidoResponse(pedidoService.save(pedidoMapper.toPedidoDto(request))));
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        pedidoService.deleteById(id);
    }
}