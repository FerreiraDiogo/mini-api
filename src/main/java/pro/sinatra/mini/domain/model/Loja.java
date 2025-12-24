package pro.sinatra.mini.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "loja", indexes = {
        @Index(name = "idx_loja_nome", columnList = "nome")
})
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Loja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private LocalDate dataCriacao;

    // comportamentos e regras de negócio podem ser adicionados aqui
}