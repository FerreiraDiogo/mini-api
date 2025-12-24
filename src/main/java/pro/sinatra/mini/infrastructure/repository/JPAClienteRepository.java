package pro.sinatra.mini.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.sinatra.mini.domain.model.Cliente;

@Repository
public interface JPAClienteRepository extends JpaRepository<Cliente, Long> {
}