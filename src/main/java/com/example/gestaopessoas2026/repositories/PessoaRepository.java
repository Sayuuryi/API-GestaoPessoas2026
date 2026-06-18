package com.example.gestaopessoas2026.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestaopessoas2026.model.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    
}
