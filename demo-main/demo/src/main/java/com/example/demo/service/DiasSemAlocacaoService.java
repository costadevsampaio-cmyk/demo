package com.example.demo.service;

import com.example.demo.entity.DiasSemAlocacao;
import com.example.demo.repository.DiasSemAlocacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DiasSemAlocacaoService {

    private final DiasSemAlocacaoRepository repository;

    public DiasSemAlocacaoService(DiasSemAlocacaoRepository repository) {
        this.repository = repository;
    }

    public List<DiasSemAlocacao> listarTodos() {
        return repository.findAll();
    }

    public Optional<DiasSemAlocacao> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public DiasSemAlocacao salvar(DiasSemAlocacao dias) {
        return repository.save(dias);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}
