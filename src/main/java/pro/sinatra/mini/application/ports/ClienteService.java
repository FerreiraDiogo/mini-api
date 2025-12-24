package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

@Service
public interface ClienteService {

     List<Cliente> findAll();

    Optional<Cliente> findById(Long id);

    Cliente save(Cliente cliente);

     void deleteById(Long id);
}
