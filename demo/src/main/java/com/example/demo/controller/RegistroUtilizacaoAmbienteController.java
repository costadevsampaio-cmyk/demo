package com.example.demo.controller;

import com.example.demo.entity.RegistroUtilizacaoAmbiente;
import com.example.demo.service.RegistroUtilizacaoAmbienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/registros-utilizacao")
public class RegistroUtilizacaoAmbienteController {

    private final RegistroUtilizacaoAmbienteService service;

    public RegistroUtilizacaoAmbienteController(RegistroUtilizacaoAmbienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<RegistroUtilizacaoAmbiente> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<RegistroUtilizacaoAmbiente> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public RegistroUtilizacaoAmbiente salvar(@RequestBody RegistroUtilizacaoAmbiente registro) {
        return service.salvar(registro);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}
