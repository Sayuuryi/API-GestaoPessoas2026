package com.example.gestaopessoas2026.services;

import com.example.gestaopessoas2026.exceptions.RequisicaoInvalidaException;
import com.example.gestaopessoas2026.exceptions.ResourceNotFoundException;
import com.example.gestaopessoas2026.model.Pessoa;
import com.example.gestaopessoas2026.repositories.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

@Service
public class PessoaService {

    private final Logger logger = Logger.getLogger(PessoaService.class.getName());
    private final PessoaRepository repository;

    public PessoaService(PessoaRepository repository) {
        this.repository = repository;
    }

    public Pessoa buscarPorId(Long id) {
        logger.info("Procurando uma pessoa");
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));
    }

    public List<Pessoa> buscarTodas() {
        logger.info("Buscando uma lista de pessoas");
        return repository.findAll();
    }

    public Pessoa criar(Pessoa pessoa) {
        logger.info("Criando uma nova entidade na base de dados");
        return repository.save(pessoa);
    }

    public Pessoa atualizar(Pessoa pessoa) {
        if (pessoa.getId() == null) {
            throw new RequisicaoInvalidaException("Id da pessoa e obrigatorio");
        }

        logger.info("Atualizando entidade na base de dados");
        Pessoa entity = repository.findById(pessoa.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));

        entity.setNome(pessoa.getNome());
        entity.setSobrenome(pessoa.getSobrenome());
        entity.setEndereco(pessoa.getEndereco());
        entity.setGenero(pessoa.getGenero());

        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Removendo entidade na base de dados ID: " + id);
        Pessoa entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros com esse ID"));
        repository.delete(entity);
    }
}
