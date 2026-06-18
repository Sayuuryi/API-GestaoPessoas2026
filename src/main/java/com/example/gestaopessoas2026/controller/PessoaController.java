package com.example.gestaopessoas2026.controller;

import com.example.gestaopessoas2026.exceptions.RequisicaoInvalidaException;
import com.example.gestaopessoas2026.model.Pessoa;
import com.example.gestaopessoas2026.services.PessoaService;
import com.example.gestaopessoas2026.services.ValidaIdService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaService pessoaService;
    private final ValidaIdService validaIdService;

    public PessoaController(PessoaService pessoaService, ValidaIdService validaIdService) {
        this.pessoaService = pessoaService;
        this.validaIdService = validaIdService;
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa buscarPorId(@PathVariable String id) {
        Long idBanco = validarEConverterId(id);
        return pessoaService.buscarPorId(idBanco);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Pessoa> buscarTodas() {
        return pessoaService.buscarTodas();
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return pessoaService.criar(pessoa);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa atualizar(@RequestBody Pessoa pessoa) {
        return pessoaService.atualizar(pessoa);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deletar(@PathVariable String id) {
        Long idBanco = validarEConverterId(id);
        pessoaService.deletar(idBanco);
        return ResponseEntity.noContent().build();
    }

    private Long validarEConverterId(String id) {
        if (!validaIdService.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }

        return validaIdService.convertToLong(id);
    }
}
