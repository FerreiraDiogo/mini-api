package pro.sinatra.mini.application.ports.repository;

import pro.sinatra.mini.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepositorioPort {
    List<Cliente> findAll();

    Optional<Cliente> findById(Long id);

    Cliente save(Cliente cliente);

    void deleteById(Long id);
}
