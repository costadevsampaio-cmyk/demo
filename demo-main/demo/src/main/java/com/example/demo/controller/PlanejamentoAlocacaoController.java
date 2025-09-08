package com.example.demo.controller;

import com.example.demo.entity.PlanejamentoAlocacao;
import com.example.demo.service.PlanejamentoAlocacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/planejamentos-alocacao")
public class PlanejamentoAlocacaoController {

    private final PlanejamentoAlocacaoService service;

    public PlanejamentoAlocacaoController(PlanejamentoAlocacaoService service) {
        this.service = service;
    }

    @GetMapping
    public List<PlanejamentoAlocacao> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<PlanejamentoAlocacao> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public PlanejamentoAlocacao salvar(@RequestBody PlanejamentoAlocacao planejamento) {
        return service.salvar(planejamento);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}
