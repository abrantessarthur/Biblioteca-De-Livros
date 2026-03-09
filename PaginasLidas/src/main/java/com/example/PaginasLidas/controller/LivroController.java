package com.example.PaginasLidas.controller;

import com.example.PaginasLidas.api.livro.Livro;
import com.example.PaginasLidas.api.livro.LivroRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@CrossOrigin
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;



    @PostMapping
    @Transactional
    public Livro cadastrar(@RequestBody Livro livro) {
        return livroRepository.save(livro);
    }

    @GetMapping
    public List<Livro> listar() {
        return livroRepository.findAll();
    }

}
