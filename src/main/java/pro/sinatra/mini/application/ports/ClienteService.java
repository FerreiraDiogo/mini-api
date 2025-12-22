package pro.sinatra.mini.application.ports;

import org.springframework.http.ResponseEntity;
import pro.sinatra.mini.infrastructure.dto.ClienteDTO;

import java.util.List;

public interface ClienteService {

     ResponseEntity<List<ClienteDTO>> findAll();

     ResponseEntity<ClienteDTO> findById(Long id);

     ResponseEntity<ClienteDTO> save(ClienteDTO cliente);

     void deleteById(Long id);
}
