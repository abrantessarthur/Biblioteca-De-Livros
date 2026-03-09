package com.example.PaginasLidas.api.livro;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "livro")
@Entity(name = "livros")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeDoLivro;
    private String anoDeLancamento;
    private int numeroDePaginas;

    public Livro(DadosLivro dadosLivro) {
        this.nomeDoLivro = dadosLivro.nomeDoLivro();
        this.anoDeLancamento = dadosLivro.anoDeLancamento();
        this.numeroDePaginas = dadosLivro.numeroDePaginas();
    }
}
