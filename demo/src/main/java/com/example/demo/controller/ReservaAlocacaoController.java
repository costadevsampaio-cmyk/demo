package com.example.demo.controller;

import com.example.demo.entity.ReservaAlocacao;
import com.example.demo.service.ReservaAlocacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reservas-alocacao")
public class ReservaAlocacaoController {

    private final ReservaAlocacaoService service;

    public ReservaAlocacaoController(ReservaAlocacaoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ReservaAlocacao> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<ReservaAlocacao> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ReservaAlocacao salvar(@RequestBody ReservaAlocacao reserva) {
        return service.salvar(reserva);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}
