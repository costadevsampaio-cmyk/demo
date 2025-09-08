package com.example.demo.service;

import com.example.demo.entity.Sala;
import com.example.demo.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalaService {

    private final SalaRepository repository;

    public SalaService(SalaRepository repository) {
        this.repository = repository;
    }

    public List<Sala> listarTodos() {
        return repository.findAll();
    }

    public Optional<Sala> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Sala salvar(Sala sala) {
        return repository.save(sala);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
