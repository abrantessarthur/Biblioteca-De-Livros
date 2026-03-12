package com.example.PaginasLidas.service;

import com.example.PaginasLidas.api.livro.DadosAtualizacaoLivro;
import com.example.PaginasLidas.api.livro.DadosLivro;
import com.example.PaginasLidas.api.livro.Livro;
import com.example.PaginasLidas.api.livro.LivroRepository;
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
        // 1. Verificamos se o campo foi enviado no JSON
        if (dados.numeroDePaginasLidas() != null) {

            Livro livro = livroRepository.getReferenceById(id);

            // Usamos Integer (com I maiúsculo) para aceitar nulos se necessário,
            // mas aqui já garantimos que não é nulo no IF acima.
            int paginasNovas = dados.numeroDePaginasLidas();
            int paginasTotal = livro.getNumeroDePaginas();

            if (paginasNovas > paginasTotal) {
                throw new RuntimeException(
                        "Páginas lidas (" + paginasNovas + ") não podem ser maiores que o total (" + paginasTotal + ")"
                );
            }
        }

        // Se dados.numeroDePaginasLidas() for null, ele pula o bloco acima
        // e permite que a avaliação de estrelas siga em frente!
    }
}