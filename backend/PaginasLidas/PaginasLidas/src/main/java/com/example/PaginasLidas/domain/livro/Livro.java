package com.example.PaginasLidas.domain.livro;

import com.example.PaginasLidas.domain.pessoa.Pessoa;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

@Table(name = "livro")
@Entity(name = "livros")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeDoLivro;
    private int anoDeLancamento;
    private int numeroDePaginas;
    private String nomeDoAutor;
    private Boolean ativo;
    private Integer numeroDePaginasLidas;

    @Enumerated(EnumType.STRING)
    private TipoDeLivro tipoDeLivro;
    private Integer avaliacaoEstrelas;

    @ManyToOne
    @JoinColumn(name = "pessoa_id")
    private Pessoa pessoa;

    public Livro(DadosLivro dadosLivro) {
        this.nomeDoAutor = dadosLivro.nomeDoAutor();
        this.nomeDoLivro = dadosLivro.nomeDoLivro();
        this.anoDeLancamento = dadosLivro.anoDeLancamento();
        this.numeroDePaginas = dadosLivro.numeroDePaginas();
        this.numeroDePaginasLidas = dadosLivro.numeroDePaginasLidas();
        this.avaliacaoEstrelas = dadosLivro.avaliacaoEstrelas();
        this.tipoDeLivro = dadosLivro.tipoDeLivro();
    }

    public void excluir() {
        this.ativo = false;
    }

    public void atualizarInformacoes(@Valid DadosAtualizacaoLivro dadosAtualizacaoLivro) {
        if (dadosAtualizacaoLivro.numeroDePaginasLidas() != null) {
            this.numeroDePaginasLidas = dadosAtualizacaoLivro.numeroDePaginasLidas();
        }
        if (dadosAtualizacaoLivro.avaliacaoEstrelas() != null) {
            this.avaliacaoEstrelas = dadosAtualizacaoLivro.avaliacaoEstrelas();
        }
    }
}
