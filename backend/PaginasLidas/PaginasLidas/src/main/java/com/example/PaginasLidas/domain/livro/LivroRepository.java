package com.example.PaginasLidas.domain.livro;

import com.example.PaginasLidas.domain.pessoa.Pessoa;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByPessoa(Pessoa pessoa, Sort sort);
}
