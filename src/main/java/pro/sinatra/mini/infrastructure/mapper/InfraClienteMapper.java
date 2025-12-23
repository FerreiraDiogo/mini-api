package pro.sinatra.mini.infrastructure.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.application.dto.ClienteDTO;
import pro.sinatra.mini.infrastructure.request.ClienteRequest;
import pro.sinatra.mini.infrastructure.response.ClienteResponse;

@Mapper(componentModel = "spring")
public interface InfraClienteMapper {

    ClienteDTO toClienteDTO(ClienteRequest cliente);
    ClienteResponse toClienteResponse(ClienteDTO cliente);
}
