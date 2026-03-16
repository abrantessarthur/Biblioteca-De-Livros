package com.example.PaginasLidas.controller;

import com.example.PaginasLidas.domain.livro.*;
import com.example.PaginasLidas.domain.pessoa.Pessoa;
import com.example.PaginasLidas.service.LivroService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@CrossOrigin
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private LivroService livroService;

    @PostMapping
    @Transactional
    public ResponseEntity<Livro> cadastrar(
            @RequestBody Livro livro,
            @AuthenticationPrincipal Pessoa pessoa) {

        livro.setPessoa(pessoa);

        Livro salvo = livroService.cadastrar(livro);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public List<DadosListagemLivro> listar(@AuthenticationPrincipal Pessoa pessoa) {
        return livroRepository
                .findByPessoa(pessoa, Sort.by("nomeDoLivro", "nomeDoAutor", "numeroDePaginas",
                        "numeroDePaginasLidas", "anoDeLancamento").ascending())
                .stream()
                .map(DadosListagemLivro::new)
                .toList();
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void excluir(@PathVariable Long id) {
        livroRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid DadosAtualizacaoLivro dados) {

        livroService.validarAtualizacao(id, dados);  // valida antes de atualizar
        var livro = livroRepository.getReferenceById(id);
        livro.atualizarInformacoes(dados);
        return ResponseEntity.ok().build();
    }
}


