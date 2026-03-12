package com.example.PaginasLidas.api.livro;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoLivro(
        Integer numeroDePaginasLidas,
        Integer avaliacaoEstrelas

){

}

