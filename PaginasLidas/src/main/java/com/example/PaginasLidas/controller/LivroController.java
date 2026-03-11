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

/*
Fácil — bom para praticar o que você já sabe
Status de leitura — "Não iniciado", "Lendo", "Concluído" com base nas páginas lidas
Filtrar/ordenar a lista — por título, autor, ano ou progresso
Validar ano de lançamento — não aceitar ano futuro ou absurdo (ex: ano 999)
Mensagem de conclusão — quando páginas lidas = total, mostrar "✅ Lido!"


Médio — vai te fazer pesquisar coisas novas
Editar todos os dados do livro, não só páginas lidas — criar um modal de edição
Busca por nome ou autor — campo de pesquisa que filtra a lista em tempo real
Paginação — se tiver muitos livros, mostrar 5 por vez com botão "próxima página"
Avaliação por estrelas — o usuário dá uma nota de 1 a 5 para cada livro
Gênero/categoria — adicionar um campo de categoria (Romance, Terror, etc.) e filtrar por ela


Difícil — vai te desafiar de verdade
Autenticação — login com usuário e senha usando Spring Security + JWT, cada um vê só seus próprios livros
Upload de capa — salvar uma imagem da capa do livro no banco ou no sistema de arquivos
Metas de leitura — "quero ler X livros esse ano", com progresso geral
Histórico de leitura — registrar quando o usuário atualizou as páginas e mostrar um gráfico de evolução
Deploy — colocar o projeto no ar de verdade, backend no Railway ou Render, frontend no Vercel ou Netlify
    */
