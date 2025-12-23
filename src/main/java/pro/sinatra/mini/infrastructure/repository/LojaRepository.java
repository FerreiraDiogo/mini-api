package pro.sinatra.mini.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.sinatra.mini.infrastructure.repository.entity.LojaEntity;

@Repository
public interface LojaRepository extends JpaRepository<LojaEntity, Long> {
}