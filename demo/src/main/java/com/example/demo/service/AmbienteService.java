package com.example.demo.service;

import com.example.demo.entity.Ambiente;
import com.example.demo.repository.AmbienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AmbienteService {

    private final AmbienteRepository repository;

    public AmbienteService(AmbienteRepository repository) {
        this.repository = repository;
    }

    public List<Ambiente> listarTodos() {
        return repository.findAll();
    }

    public Optional<Ambiente> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Ambiente salvar(Ambiente ambiente) {
        return repository.save(ambiente);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}
