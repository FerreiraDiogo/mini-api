package pro.sinatra.mini.infrastructure.request;

public record ClienteRequest(
    String nome,
    String email,
    LojaRequest loja
) {
}
