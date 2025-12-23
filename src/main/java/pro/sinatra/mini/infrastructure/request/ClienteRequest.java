package pro.sinatra.mini.infrastructure.request;

import pro.sinatra.mini.application.dto.LojaDTO;

public record ClienteRequest(
    Long id,
    String nome,
    String email,
    LojaDTO loja
) {
}
