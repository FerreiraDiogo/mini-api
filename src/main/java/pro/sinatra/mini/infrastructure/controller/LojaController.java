package pro.sinatra.mini.infrastructure.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.sinatra.mini.application.ports.LojaService;
import pro.sinatra.mini.infrastructure.mapper.InfraLojaMapper;
import pro.sinatra.mini.infrastructure.request.LojaRequest;
import pro.sinatra.mini.infrastructure.response.LojaResponse;

import java.util.List;

@RestController
@RequestMapping("/lojas")
@RequiredArgsConstructor
public class LojaController {

    private final LojaService lojaService;
    private final InfraLojaMapper lojaMapper;

    @GetMapping
    public ResponseEntity<List<LojaResponse>> findAll() {
        return ResponseEntity.ok(lojaService.findAll().stream().map(lojaMapper::toLojaResponse).toList());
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