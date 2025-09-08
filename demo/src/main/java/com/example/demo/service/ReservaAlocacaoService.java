package com.example.demo.service;

import com.example.demo.entity.ReservaAlocacao;
import com.example.demo.repository.ReservaAlocacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaAlocacaoService {

    private final ReservaAlocacaoRepository repository;

    public ReservaAlocacaoService(ReservaAlocacaoRepository repository) {
        this.repository = repository;
    }

    public List<ReservaAlocacao> listarTodos() {
        return repository.findAll();
    }

    public Optional<ReservaAlocacao> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public ReservaAlocacao salvar(ReservaAlocacao reserva) {
        return repository.save(reserva);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}
