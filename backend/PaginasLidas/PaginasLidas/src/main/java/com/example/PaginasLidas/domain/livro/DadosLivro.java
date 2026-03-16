package com.example.PaginasLidas.domain.livro;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosLivro(

        @NotBlank
        String nomeDoLivro,

        @NotNull
        int anoDeLancamento,

        @NotBlank
        int numeroDePaginas,

        @NotNull
        TipoDeLivro tipoDeLivro,

        @NotNull
        String nomeDoAutor,

        Integer numeroDePaginasLidas,

        Integer avaliacaoEstrelas

        ) {
}
