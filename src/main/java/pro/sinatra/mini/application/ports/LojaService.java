package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.domain.model.Loja;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;

import java.util.Optional;

@Service
public interface LojaService {

    PaginationResult<Loja> findAll(PaginationRequest pagination);

    Optional<Loja> findById(Long id);

    Loja save(Loja loja);

    void deleteById(Long id);
}
