package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.ports.ClienteService;
import pro.sinatra.mini.infrastructure.dto.ClienteDTO;
import pro.sinatra.mini.infrastructure.repository.ClienteRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {


    private final ClienteRepository clienteRepository;

    public ResponseEntity<List<ClienteDTO>> findAll() {
        return clienteRepository.findAll();
    }

    public ResponseEntity<ClienteDTO> findById(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public ResponseEntity<ClienteDTO> save(ClienteDTO cliente) {
        return clienteRepository.save(cliente);
    }

    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }
}