package com.example.PaginasLidas.api.pessoa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "pessoas")
@Entity(name = "Pessoa")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String senha;
    private String dataDeNascimento;
    private Long cpf;
    @Enumerated(EnumType.STRING)
    private Genero genero;

    public Pessoa(DadosPessoa dadosPessoa) {
        this.senha = dadosPessoa.senha();
        this.nome = dadosPessoa.nome();
        this.email = dadosPessoa.email();
        this.dataDeNascimento = dadosPessoa.dataDeNascimento();
        this.cpf = dadosPessoa.cpf();
    }
}
