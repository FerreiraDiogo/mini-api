package pro.sinatra.mini.infrastructure.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.sinatra.mini.application.service.LojaServiceImpl;
import pro.sinatra.mini.infrastructure.dto.LojaDTO;

import java.util.List;

@RestController
@RequestMapping("/lojas")
@RequiredArgsConstructor
public class LojaController {

    private final LojaServiceImpl lojaService;

    @GetMapping
    public ResponseEntity<List<LojaDTO>> findAll() {
        return lojaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LojaDTO> findById(@PathVariable Long id) {
        return lojaService.findById(id);
    }

    @PostMapping
    public ResponseEntity<LojaDTO> save(@RequestBody LojaDTO loja) {
        return lojaService.save(loja);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        lojaService.deleteById(id);
    }
}