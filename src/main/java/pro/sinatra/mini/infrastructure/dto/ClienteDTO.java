package pro.sinatra.mini.infrastructure.dto;

public record ClienteDTO(
    Long id,
    String nome,
    String email,
    LojaDTO loja
) {
}
