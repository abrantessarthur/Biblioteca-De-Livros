package com.example.PaginasLidas.controller;

import com.example.PaginasLidas.api.livro.*;
import com.example.PaginasLidas.service.LivroService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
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
    public ResponseEntity<Livro> cadastrar(@RequestBody Livro livro) {
        Livro salvo = livroService.cadastrar(livro);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public List<DadosListagemLivro> listar() {
        return livroRepository.findAll(Sort.by("nomeDoLivro", "nomeDoAutor", "numeroDePaginas", "numeroDePaginasLidas", "anoDeLancamento").ascending())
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


