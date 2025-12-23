package pro.sinatra.mini.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Loja {

    private Long id;
    private String nome;
    private LocalDate dataCriacao;

    // comportamentos e regras de negócio podem ser adicionados aqui
}