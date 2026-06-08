package com.example.gestaopessoas2026.controller;

import com.example.gestaopessoas2026.exceptions.AcessoNaoAutorizadoException;
import com.example.gestaopessoas2026.exceptions.RequisicaoInvalidaException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteExcecoesController {

    @GetMapping("/teste/int/{v1}")
    public String testeErroInterno(@PathVariable Integer v1) {
        if (v1 == 1) {
            throw new RuntimeException("Erro interno");
        }
        return "Sem erro";
    }

    @GetMapping("/teste/bad/{v1}")
    public String testeRequisicaoInvalida(@PathVariable Integer v1) {
        if (v1 == 2) {
            throw new RequisicaoInvalidaException("Requisicao invalida");
        }
        return "Sem erro";
    }

    @GetMapping("/teste/nao/{v1}")
    public String testeNaoAutorizado(@PathVariable Integer v1) {
        if (v1 == 3) {
            throw new AcessoNaoAutorizadoException("Acesso nao autorizado");
        }
        return "Sem erro";
    }
}
