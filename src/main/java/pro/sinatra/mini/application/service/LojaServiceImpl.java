package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.ports.LojaService;
import pro.sinatra.mini.infrastructure.dto.LojaDTO;
import pro.sinatra.mini.infrastructure.repository.LojaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LojaServiceImpl implements LojaService {

    private final LojaRepository lojaRepository;

    @Override
    public ResponseEntity<List<LojaDTO>> findAll() {
        return lojaRepository.findAll();
    }

    @Override
    public ResponseEntity<LojaDTO> findById(Long id) {
        return lojaRepository.findById(id).orElse(null);
    }

    @Override
    public ResponseEntity<LojaDTO> save(LojaDTO loja) {
        return lojaRepository.save(loja);
    }

    @Override
    public void deleteById(Long id) {
        lojaRepository.deleteById(id);
    }
}