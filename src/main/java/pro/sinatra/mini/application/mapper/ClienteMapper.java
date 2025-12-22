package pro.sinatra.mini.application.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.domain.entity.Cliente;
import pro.sinatra.mini.infrastructure.dto.ClienteDTO;

@Mapper
public interface ClienteMapper {

    ClienteDTO toClienteDto(Cliente cliente);
}
