package com.example.PaginasLidas.controller;

import com.example.PaginasLidas.domain.pessoa.DadosPessoa;
import com.example.PaginasLidas.domain.pessoa.Pessoa;
import com.example.PaginasLidas.domain.pessoa.PessoaRepository;
import com.example.PaginasLidas.infra.security.DadosTokenJWT;
import com.example.PaginasLidas.infra.security.TokenService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pessoas")
@CrossOrigin
public class PessoaController {

    @Autowired
    private PessoaRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    // ✅ CADASTRAR PESSOA
    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosPessoa dados) {

        // ✅ verifica se já existe antes de salvar
        if (repository.findByLogin(dados.login()) != null) {
            return ResponseEntity.status(409).body("Email já cadastrado");
        }

        Pessoa pessoa = new Pessoa();
        pessoa.setLogin(dados.login());
        pessoa.setSenha(encoder.encode(dados.senha()));

        repository.save(pessoa);

        return ResponseEntity.ok().build();
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosPessoa dados) {
        try {
            var authenticationToken =
                    new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
            var authentication = manager.authenticate(authenticationToken);
            var tokenJWT = tokenService.gerarToken((Pessoa) authentication.getPrincipal());
            System.out.println("TOKEN GERADO: " + tokenJWT);
            return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
        } catch (Exception e) {
            System.out.println("ERRO NO LOGIN: " + e.getMessage());
            throw e;
        }
    }
}