package pro.sinatra.mini.application.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.domain.entity.Pedido;
import pro.sinatra.mini.infrastructure.dto.PedidoDTO;

@Mapper
public interface PedidoMapper {

    PedidoDTO toPedidoDto(Pedido pedido);
}
