package com.example.PaginasLidas.domain.livro;

public record DadosListagemLivro(Long id,
         String nomeDoLivro,
         String nomeDoAutor,
         int numeroDePaginas,
         Integer numeroDePaginasLidas,
         Integer avaliacaoEstrelas,
         int anoDeLancamento,
         TipoDeLivro tipoDeLivro) {

    public DadosListagemLivro(Livro livro) {
        this(livro.getId(), livro.getNomeDoLivro(), livro.getNomeDoAutor(), livro.getNumeroDePaginas(), livro.getNumeroDePaginasLidas(), livro.getAvaliacaoEstrelas(), livro.getAnoDeLancamento(), livro.getTipoDeLivro());

    }
}



