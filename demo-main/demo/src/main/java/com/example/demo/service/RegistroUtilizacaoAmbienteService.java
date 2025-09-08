package com.example.demo.service;

import com.example.demo.entity.RegistroUtilizacaoAmbiente;
import com.example.demo.repository.RegistroUtilizacaoAmbienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroUtilizacaoAmbienteService {

    private final RegistroUtilizacaoAmbienteRepository repository;

    public RegistroUtilizacaoAmbienteService(RegistroUtilizacaoAmbienteRepository repository) {
        this.repository = repository;
    }

    public List<RegistroUtilizacaoAmbiente> listarTodos() {
        return repository.findAll();
    }

    public Optional<RegistroUtilizacaoAmbiente> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public RegistroUtilizacaoAmbiente salvar(RegistroUtilizacaoAmbiente registro) {
        return repository.save(registro);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}
