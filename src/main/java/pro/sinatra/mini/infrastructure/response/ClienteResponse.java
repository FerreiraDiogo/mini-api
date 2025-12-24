package pro.sinatra.mini.infrastructure.response;

public record ClienteResponse(
    Long id,
    String nome,
    String email,
    LojaResponse loja
) {
}
