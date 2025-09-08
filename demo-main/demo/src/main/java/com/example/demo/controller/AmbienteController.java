package com.example.demo.controller;

import com.example.demo.entity.Ambiente;
import com.example.demo.service.AmbienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/ambientes")
public class AmbienteController {

    private final AmbienteService service;

    public AmbienteController(AmbienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ambiente> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Ambiente> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Ambiente salvar(@RequestBody Ambiente ambiente) {
        return service.salvar(ambiente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}
