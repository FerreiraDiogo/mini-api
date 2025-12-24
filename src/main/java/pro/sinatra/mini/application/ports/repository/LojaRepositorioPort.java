package pro.sinatra.mini.application.ports.repository;

import pro.sinatra.mini.domain.model.Loja;

import java.util.List;
import java.util.Optional;

public interface LojaRepositorioPort {

    List<Loja> findAll();

    Optional<Loja> findById(Long id);

    Loja save(Loja loja);

    void deleteById(Long id);
}
