package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.mapper.ClienteMapper;
import pro.sinatra.mini.application.ports.ClienteService;
import pro.sinatra.mini.domain.entity.Cliente;
import pro.sinatra.mini.infrastructure.dto.ClienteDTO;
import pro.sinatra.mini.infrastructure.repository.ClienteRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper mapper;

    public ResponseEntity<List<ClienteDTO>> findAll() {
        return ResponseEntity.ok(clienteRepository.findAll().stream().map(mapper::toClienteDto).toList());
    }

    public ResponseEntity<ClienteDTO> findById(Long id) {
        return ResponseEntity.ok(mapper.toClienteDto(clienteRepository.findById(id).orElse(null)));
    }

    public ResponseEntity<ClienteDTO> save(ClienteDTO cliente) {
        Cliente entidadeCliente = mapper.toCliente(cliente);
        return ResponseEntity.ok(mapper.toClienteDto(clienteRepository.save(entidadeCliente)));
    }

    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }
}