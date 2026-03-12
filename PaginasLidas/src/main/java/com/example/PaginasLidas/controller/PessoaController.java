package com.example.PaginasLidas.controller;

import com.example.PaginasLidas.domain.pessoa.DadosPessoa;
import com.example.PaginasLidas.domain.pessoa.Pessoa;
import com.example.PaginasLidas.domain.pessoa.PessoaRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/login")
@CrossOrigin
public class PessoaController {

    @Autowired
    private AuthenticationManager manager;

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosPessoa dadosPessoa){
        var token = new UsernamePasswordAuthenticationToken(dadosPessoa.login(), dadosPessoa.senha());
        var authentication = manager.authenticate(token);

        return ResponseEntity.ok().build();
    }




}
