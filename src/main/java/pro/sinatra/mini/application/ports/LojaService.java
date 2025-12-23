package pro.sinatra.mini.application.ports;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.infrastructure.dto.LojaDTO;

import java.util.List;

@Service
public interface LojaService {


     ResponseEntity<List<LojaDTO>> findAll();

     ResponseEntity<LojaDTO> findById(Long id);

     ResponseEntity<LojaDTO> save(LojaDTO loja);

     void deleteById(Long id);
}
