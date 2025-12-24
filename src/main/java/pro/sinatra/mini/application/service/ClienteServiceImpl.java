package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.ports.ClienteService;
import pro.sinatra.mini.application.ports.repository.ClienteRepositorioPort;
import pro.sinatra.mini.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepositorioPort clienteRepository;

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }
}