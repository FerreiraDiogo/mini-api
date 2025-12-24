package pro.sinatra.mini.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.sinatra.mini.domain.model.Loja;

@Repository
public interface JPALojaRepository extends JpaRepository<Loja, Long> {
}