package pro.sinatra.mini.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.sinatra.mini.domain.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}