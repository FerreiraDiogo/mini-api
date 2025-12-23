package pro.sinatra.mini.application.ports;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.infrastructure.dto.ClienteDTO;

import java.util.List;

@Service
public interface ClienteService {

     ResponseEntity<List<ClienteDTO>> findAll();

     ResponseEntity<ClienteDTO> findById(Long id);

     ResponseEntity<ClienteDTO> save(ClienteDTO cliente);

     void deleteById(Long id);
}
