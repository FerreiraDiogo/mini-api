package pro.sinatra.mini.infrastructure.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.domain.model.Loja;
import pro.sinatra.mini.infrastructure.request.LojaRequest;
import pro.sinatra.mini.infrastructure.response.LojaResponse;

@Mapper(componentModel = "spring")
public interface LojaMapper {

    Loja toLoja(LojaRequest request);
    LojaResponse toLojaResponse(Loja loja);
}
