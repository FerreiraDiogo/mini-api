package pro.sinatra.mini.infrastructure.response;

import pro.sinatra.mini.application.dto.LojaDTO;

public record ClienteResponse(
    Long id,
    String nome,
    String email,
    LojaDTO loja
) {
}
