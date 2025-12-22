package pro.sinatra.mini.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.sinatra.mini.domain.entity.Loja;

public interface LojaRepository extends JpaRepository<Loja, Long> {
}