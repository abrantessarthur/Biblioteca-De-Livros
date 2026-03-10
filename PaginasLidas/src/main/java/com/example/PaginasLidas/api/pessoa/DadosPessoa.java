package com.example.PaginasLidas.api.pessoa;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosPessoa(
        @NotBlank
        String senha,

        @NotBlank
        String nome,

        @NotBlank @Email
        String email,

        @NotBlank
        String dataDeNascimento,

        @NotBlank
        Long cpf,

        @NotNull
        Genero genero
) {
}
