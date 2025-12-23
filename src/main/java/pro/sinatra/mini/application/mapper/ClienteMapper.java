package pro.sinatra.mini.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import pro.sinatra.mini.domain.entity.Cliente;
import pro.sinatra.mini.domain.entity.Loja;
import pro.sinatra.mini.infrastructure.dto.ClienteDTO;
import pro.sinatra.mini.infrastructure.dto.LojaDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    ClienteDTO toClienteDto(Cliente cliente);
    Cliente toCliente(ClienteDTO clienteDTO);



}
