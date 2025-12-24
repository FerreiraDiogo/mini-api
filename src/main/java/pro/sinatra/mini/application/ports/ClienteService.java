package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.ClienteDTO;
import pro.sinatra.mini.domain.model.Cliente;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;

import java.util.Optional;

@Service
public interface ClienteService {

    PaginationResult<Cliente> findAll(PaginationRequest pagination);

    Optional<Cliente> findById(Long id);

    Cliente save(ClienteDTO cliente);

    void deleteById(Long id);
}
