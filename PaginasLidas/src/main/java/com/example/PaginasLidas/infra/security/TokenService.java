package com.example.PaginasLidas.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.example.PaginasLidas.domain.pessoa.Pessoa;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;

@Service
public class TokenService {
    public String gerarToken(Pessoa pessoa){
        try {
            var algoritimo = Algorithm.HMAC256("12345");
            return JWT.create()
                    .withIssuer("API Biblioteca")
                    .withSubject(pessoa.getLogin())
                    .withClaim("id", pessoa.getId())
                    .withExpiresAt(dataExpiracao())
                    .sign(algoritimo);
        } catch (JWTCreationException exception){
            throw new RuntimeException("erro ao gerar token", exception);
        }
    }

    private Instant dataExpiracao() {
        return LocalDateTime.now().plus()
    }
}
