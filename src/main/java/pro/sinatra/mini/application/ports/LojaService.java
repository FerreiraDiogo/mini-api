package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.LojaDTO;

import java.util.List;

@Service
public interface LojaService {


     List<LojaDTO> findAll();

     LojaDTO findById(Long id);

     LojaDTO save(LojaDTO loja);

     void deleteById(Long id);
}
