package pro.sinatra.mini.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pro.sinatra.mini.domain.entity.ItemPedido;
import pro.sinatra.mini.domain.entity.Pedido;
import pro.sinatra.mini.infrastructure.dto.ItemPedidoDTO;
import pro.sinatra.mini.infrastructure.dto.PedidoDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    PedidoDTO toPedidoDto(Pedido pedido);
    Pedido toPedido(PedidoDTO pedidoDTO);

    @Mapping(target = "pedido", ignore = true)
    ItemPedidoDTO toItemPedidoDto(ItemPedido itemPedido);
}
