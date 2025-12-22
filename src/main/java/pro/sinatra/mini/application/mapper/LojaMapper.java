package pro.sinatra.mini.application.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.domain.entity.Loja;
import pro.sinatra.mini.infrastructure.dto.LojaDTO;

@Mapper
public interface LojaMapper {

    LojaDTO toLojaDto(Loja loja);
}
