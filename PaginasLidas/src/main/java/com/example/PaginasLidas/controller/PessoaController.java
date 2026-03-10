package com.example.PaginasLidas.controller;

import com.example.PaginasLidas.api.pessoa.Pessoa;
import com.example.PaginasLidas.api.pessoa.PessoaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoa")
@CrossOrigin
public class PessoaController {

    @Autowired
    private PessoaRepository pessoaRepository;


    @PostMapping
    @Transactional
    public Pessoa cadastrar (@RequestBody Pessoa pessoa){
        return pessoaRepository.save(pessoa);
    }

    @GetMapping
    public List<Pessoa> listar () {
        return pessoaRepository.findAll();
    }


    @DeleteMapping("/{id}")
    @Transactional
    public void excluir(@PathVariable Long id){
        pessoaRepository.deleteById(id);
    }


}
