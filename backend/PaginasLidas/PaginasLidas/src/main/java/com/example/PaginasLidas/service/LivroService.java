package com.example.PaginasLidas.service;

import com.example.PaginasLidas.domain.livro.DadosAtualizacaoLivro;
import com.example.PaginasLidas.domain.livro.Livro;
import com.example.PaginasLidas.domain.livro.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public Livro cadastrar(Livro livro) {
        if (livro.getNumeroDePaginasLidas() > livro.getNumeroDePaginas()) {
            throw new RuntimeException("Páginas lidas não podem ser maiores que o total de páginas");
        }
        if (livro.getAnoDeLancamento() > 2026 || livro.getAnoDeLancamento() < 1000){
            throw new RuntimeException("Proibido anos depois de 2026 e antes de 1000");
        }
        return livroRepository.save(livro);

    }

    public void validarAtualizacao(Long id, DadosAtualizacaoLivro dados) {
        if (dados.numeroDePaginasLidas() != null) {

            Livro livro = livroRepository.getReferenceById(id);

            int paginasNovas = dados.numeroDePaginasLidas();
            int paginasTotal = livro.getNumeroDePaginas();

            if (paginasNovas > paginasTotal) {
                throw new RuntimeException(
                        "Páginas lidas (" + paginasNovas + ") não podem ser maiores que o total (" + paginasTotal + ")"
                );
            }
        }
    }

}