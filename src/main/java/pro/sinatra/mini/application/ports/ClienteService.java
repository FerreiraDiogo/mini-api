package pro.sinatra.mini.application.ports;

import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.ClienteDTO;

import java.util.List;

@Service
public interface ClienteService {

     List<ClienteDTO> findAll();

     ClienteDTO findById(Long id);

     ClienteDTO save(ClienteDTO cliente);

     void deleteById(Long id);
}
