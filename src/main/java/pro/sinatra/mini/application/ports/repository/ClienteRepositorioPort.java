package pro.sinatra.mini.application.ports.repository;

import pro.sinatra.mini.domain.model.Cliente;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;

import java.util.Optional;

public interface ClienteRepositorioPort {

    PaginationResult<Cliente> findAll(PaginationRequest pagination);

    Optional<Cliente> findById(Long id);

    Cliente save(Cliente cliente);

    void deleteById(Long id);
}
