package com.example.demo.service;

import com.example.demo.entity.PlanejamentoAlocacao;
import com.example.demo.repository.PlanejamentoAlocacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanejamentoAlocacaoService {

    private final PlanejamentoAlocacaoRepository repository;

    public PlanejamentoAlocacaoService(PlanejamentoAlocacaoRepository repository) {
        this.repository = repository;
    }

    public List<PlanejamentoAlocacao> listarTodos() {
        return repository.findAll();
    }

    public Optional<PlanejamentoAlocacao> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public PlanejamentoAlocacao salvar(PlanejamentoAlocacao planejamento) {
        return repository.save(planejamento);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}
