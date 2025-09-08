package com.example.demo.controller;

import com.example.demo.entity.Sala;
import com.example.demo.service.SalaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/salas")
public class SalaController {

    private final SalaService service;

    public SalaController(SalaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Sala> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Sala> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Sala salvar(@RequestBody Sala sala) {
        return service.salvar(sala);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
