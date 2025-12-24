package pro.sinatra.mini.infrastructure.request;

public record ClienteRequest(
    Long id,
    String nome,
    String email,
    LojaRequest loja
) {
}
