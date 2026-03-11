package com.example.PaginasLidas.api.livro;

import jakarta.validation.constraints.NotNull;

public record DadosListagemLivro(Long id,
         String nomeDoLivro,
         String nomeDoAutor,
         int numeroDePaginas,
         Integer numeroDePaginasLidas,
         int anoDeLancamento) {

    public DadosListagemLivro(Livro livro) {
        this(livro.getId(),
          livro.getNomeDoLivro(),
                livro.getNomeDoAutor(),
         livro.getNumeroDePaginas(),
         livro.getNumeroDePaginasLidas(),
         livro.getAnoDeLancamento());
    }
}


