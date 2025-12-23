package pro.sinatra.mini.application.dto;

public record ClienteDTO(
    Long id,
    String nome,
    String email,
    LojaDTO loja
) {
}
