package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.domain.model.Loja;

import java.util.List;
import java.util.Optional;

@Service
public interface LojaService {


     List<Loja> findAll();

     Optional<Loja> findById(Long id);

    Loja save(Loja loja);

     void deleteById(Long id);
}
