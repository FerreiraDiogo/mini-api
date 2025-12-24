package pro.sinatra.mini.infrastructure.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.domain.model.Pedido;
import pro.sinatra.mini.infrastructure.request.PedidoRequest;
import pro.sinatra.mini.infrastructure.response.PedidoResponse;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    Pedido toPedidoDto(PedidoRequest request);
    PedidoResponse toPedidoResponse(Pedido dto);
}
