package pro.sinatra.mini.application.dto;

public record ClienteDTO(
    String nome,
    String email,
    Long lojaId
) {
}
