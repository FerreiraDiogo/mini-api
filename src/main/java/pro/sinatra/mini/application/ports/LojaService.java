package pro.sinatra.mini.application.ports;

import org.springframework.http.ResponseEntity;
import pro.sinatra.mini.infrastructure.dto.LojaDTO;

import java.util.List;

public interface LojaService {


     ResponseEntity<List<LojaDTO>> findAll();

     ResponseEntity<LojaDTO> findById(Long id);

     ResponseEntity<LojaDTO> save(LojaDTO loja);

     void deleteById(Long id);
}
