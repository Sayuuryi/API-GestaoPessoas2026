package com.example.gestaopessoas2026.services;

import com.example.gestaopessoas2026.exceptions.RequisicaoInvalidaException;
import com.example.gestaopessoas2026.model.Pessoa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PessoaService {

    private final List<Pessoa> pessoas = new ArrayList<>();
    private Long contador = 2L;

    public PessoaService() {
        pessoas.add(new Pessoa(1L, "Joao", "Silva", "Rua A", "Masculino"));
        pessoas.add(new Pessoa(2L, "Maria", "Santos", "Rua B", "Feminino"));
    }

    public Pessoa buscarPorId(String id) {
        Long idPessoa = converterId(id);

        for (Pessoa pessoa : pessoas) {
            if (pessoa.getId().equals(idPessoa)) {
                return pessoa;
            }
        }

        throw new RequisicaoInvalidaException("Pessoa nao encontrada");
    }

    public List<Pessoa> buscarTodas() {
        return pessoas;
    }

    public Pessoa criar(Pessoa pessoa) {
        contador++;
        pessoa.setId(contador);
        pessoas.add(pessoa);
        return pessoa;
    }

    public Pessoa atualizar(Pessoa pessoa) {
        if (pessoa.getId() == null) {
            throw new RequisicaoInvalidaException("Id da pessoa e obrigatorio");
        }

        Pessoa pessoaSalva = buscarPorId(pessoa.getId().toString());
        pessoaSalva.setNome(pessoa.getNome());
        pessoaSalva.setSobrenome(pessoa.getSobrenome());
        pessoaSalva.setEndereco(pessoa.getEndereco());
        pessoaSalva.setGenero(pessoa.getGenero());

        return pessoaSalva;
    }

    public void deletar(String id) {
        Pessoa pessoa = buscarPorId(id);
        pessoas.remove(pessoa);
    }

    private Long converterId(String id) {
        try {
            return Long.parseLong(id);
        } catch (NumberFormatException e) {
            throw new RequisicaoInvalidaException("Id invalido");
        }
    }
}
