package pro.sinatra.mini.application.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.application.dto.LojaDTO;
import pro.sinatra.mini.infrastructure.repository.entity.LojaEntity;

@Mapper(componentModel = "spring")
public interface LojaMapper {

    LojaDTO toLojaDto(LojaEntity loja);
    LojaEntity toLoja(LojaDTO lojaDTO);
}
