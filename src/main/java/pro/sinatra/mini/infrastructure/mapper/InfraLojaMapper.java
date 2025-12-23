package pro.sinatra.mini.infrastructure.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.application.dto.LojaDTO;
import pro.sinatra.mini.infrastructure.request.LojaRequest;
import pro.sinatra.mini.infrastructure.response.LojaResponse;

@Mapper(componentModel = "spring")
public interface InfraLojaMapper {

    LojaDTO toLojaDto(LojaRequest request);
    LojaResponse toLojaResponse(LojaDTO dto);
}
