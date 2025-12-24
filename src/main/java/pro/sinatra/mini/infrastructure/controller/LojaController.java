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
public class LojaController {

    private final LojaService lojaService;
    private final LojaMapper lojaMapper;

    @GetMapping
    public ResponseEntity<PaginationResult<LojaResponse>> findAll(@PageableDefault(size = 20) Pageable pageable) {

        PaginationRequest paginationRequest = PaginationUtils.obterPaginationRequest(pageable);
        PaginationResult<Loja> result = lojaService.findAll(paginationRequest);
        List<LojaResponse> content = result.content().stream().map(lojaMapper::toLojaResponse).collect(Collectors.toList());
        PaginationResult<LojaResponse> response = new PaginationResult<>(content, result.totalElements(), result.page(), result.size(), result.totalPages());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LojaResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(lojaMapper.toLojaResponse(lojaService.findById(id).orElse(null)));
    }

    @PostMapping
    public ResponseEntity<LojaResponse> save(@RequestBody LojaRequest request) {
        return ResponseEntity.ok(lojaMapper.toLojaResponse(lojaService.save(lojaMapper.toLoja(request))));
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        lojaService.deleteById(id);
    }
}