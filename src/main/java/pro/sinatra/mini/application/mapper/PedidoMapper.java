package pro.sinatra.mini.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pro.sinatra.mini.application.dto.ItemPedidoDTO;
import pro.sinatra.mini.application.dto.PedidoDTO;
import pro.sinatra.mini.infrastructure.repository.entity.ItemPedidoEntity;
import pro.sinatra.mini.infrastructure.repository.entity.PedidoEntity;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    PedidoDTO toPedidoDto(PedidoEntity pedido);
    PedidoEntity toPedido(PedidoDTO pedidoDTO);

    @Mapping(target = "pedido", ignore = true)
    ItemPedidoDTO toItemPedidoDto(ItemPedidoEntity itemPedido);
}
