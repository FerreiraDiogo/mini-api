package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.mapper.LojaMapper;
import pro.sinatra.mini.application.ports.LojaService;
import pro.sinatra.mini.infrastructure.dto.LojaDTO;
import pro.sinatra.mini.infrastructure.repository.LojaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LojaServiceImpl implements LojaService {

    private final LojaRepository lojaRepository;
    private final LojaMapper mapper;

    @Override
    public ResponseEntity<List<LojaDTO>> findAll() {
        return ResponseEntity.ok(lojaRepository.findAll().stream().map(mapper::toLojaDto).toList());
    }

    @Override
    public ResponseEntity<LojaDTO> findById(Long id) {
        return ResponseEntity.ok(mapper.toLojaDto(lojaRepository.findById(id).orElse(null)));
    }

    @Override
    public ResponseEntity<LojaDTO> save(LojaDTO loja) {
        var entidadeLoja = mapper.toLoja(loja);
        return ResponseEntity.ok(mapper.toLojaDto(lojaRepository.save(entidadeLoja)));
    }

    @Override
    public void deleteById(Long id) {
        lojaRepository.deleteById(id);
    }
}