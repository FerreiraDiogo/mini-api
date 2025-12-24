package pro.sinatra.mini.infrastructure.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.application.dto.ClienteDTO;
import pro.sinatra.mini.domain.model.Cliente;
import pro.sinatra.mini.infrastructure.request.ClienteRequest;
import pro.sinatra.mini.infrastructure.response.ClienteResponse;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    Cliente toCliente(ClienteRequest cliente);
    ClienteResponse toClienteResponse(Cliente cliente);
    ClienteDTO toClienteDTO(ClienteRequest clienteRequest);
}
