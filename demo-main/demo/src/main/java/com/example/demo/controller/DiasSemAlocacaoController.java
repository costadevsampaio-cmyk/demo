package com.example.demo.controller;

import com.example.demo.entity.DiasSemAlocacao;
import com.example.demo.service.DiasSemAlocacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/dias-sem-alocacao")
public class DiasSemAlocacaoController {

    private final DiasSemAlocacaoService service;

    public DiasSemAlocacaoController(DiasSemAlocacaoService service) {
        this.service = service;
    }

    @GetMapping
    public List<DiasSemAlocacao> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<DiasSemAlocacao> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public DiasSemAlocacao salvar(@RequestBody DiasSemAlocacao dias) {
        return service.salvar(dias);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}
