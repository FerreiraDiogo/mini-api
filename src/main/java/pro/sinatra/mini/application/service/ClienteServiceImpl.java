package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.ClienteDTO;
import pro.sinatra.mini.application.mapper.ClienteMapper;
import pro.sinatra.mini.application.ports.ClienteService;
import pro.sinatra.mini.infrastructure.repository.ClienteRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper mapper;

    public List<ClienteDTO> findAll() {
        return clienteRepository.findAll().stream().map(mapper::toClienteDto).toList();
    }

    public ClienteDTO findById(Long id) {
        return mapper.toClienteDto(clienteRepository.findById(id).orElse(null));
    }

    public ClienteDTO save(ClienteDTO cliente) {
        var entidadeCliente = mapper.toCliente(cliente);
        return mapper.toClienteDto(clienteRepository.save(entidadeCliente));
    }

    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }
}