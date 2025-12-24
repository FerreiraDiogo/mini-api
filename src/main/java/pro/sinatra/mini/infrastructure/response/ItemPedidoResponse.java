package pro.sinatra.mini.infrastructure.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name = "ItemPedidoResponse", description = "Item dentro de um pedido - response")
public record ItemPedidoResponse(
        @Schema(description = "Identificador do item", example = "1")
        Long id,
        @Schema(description = "Descrição do produto", example = "Produto X")
        String descricaoProduto,
        @Schema(description = "Quantidade do item", example = "2")
        Integer quantidade,
        @Schema(description = "Preço unitário do item", example = "50.00")
        BigDecimal precoUnitario,
        @Schema(description = "Total do item", example = "100.00")
        BigDecimal totalItem
) {
}
