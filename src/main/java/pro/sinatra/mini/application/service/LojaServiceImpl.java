package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.ports.LojaService;
import pro.sinatra.mini.application.ports.repository.LojaRepositorioPort;
import pro.sinatra.mini.domain.model.Loja;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LojaServiceImpl implements LojaService {

    private final LojaRepositorioPort lojaRepository;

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
        lojaRepository.deleteById(id);
    }
}