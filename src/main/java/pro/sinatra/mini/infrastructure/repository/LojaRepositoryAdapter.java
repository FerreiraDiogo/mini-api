package pro.sinatra.mini.infrastructure.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pro.sinatra.mini.application.ports.repository.LojaRepositorioPort;
import pro.sinatra.mini.domain.model.Loja;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LojaRepositoryAdapter implements LojaRepositorioPort {

    private final JPALojaRepository lojaRepository;

    @Override
    public List<Loja> findAll() {
        return lojaRepository.findAll();
    }

    @Override
    public Optional<Loja> findById(Long id) {
        return lojaRepository.findById(id);
    }

    @Override
    public Loja save(Loja loja) {
        return lojaRepository.save(loja);
    }

    @Override
    public void deleteById(Long id) {

    }
}
