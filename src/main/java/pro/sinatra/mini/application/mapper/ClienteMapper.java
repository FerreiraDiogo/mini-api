package pro.sinatra.mini.application.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.application.dto.ClienteDTO;
import pro.sinatra.mini.infrastructure.repository.entity.ClienteEntity;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    ClienteDTO toClienteDto(ClienteEntity cliente);
    ClienteEntity toCliente(ClienteDTO clienteDTO);



}
