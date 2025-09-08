package com.example.demo.entity;


import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "ambiente")
public class Ambiente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ambienteId;

    private String ambienteDescricao;
    private Integer ambienteAndar;
    private String ambienteTipo;
    private Integer ambienteNumeroPcs;
    private Integer ambienteCapacidade;
    private Integer ambienteStatus;

    @OneToMany(mappedBy = "ambiente")
    private List<DiasSemAlocacao> diasSemAlocacao;

    @OneToMany(mappedBy = "ambiente")
    private List<PlanejamentoAlocacao> planejamentos;

    @OneToMany(mappedBy = "ambiente")
    private List<RegistroUtilizacaoAmbiente> registros;

    public Integer getAmbienteId() {
        return ambienteId;
    }

    public void setAmbienteId(Integer ambienteId) {
        this.ambienteId = ambienteId;
    }

    public String getAmbienteDescricao() {
        return ambienteDescricao;
    }

    public void setAmbienteDescricao(String ambienteDescricao) {
        this.ambienteDescricao = ambienteDescricao;
    }

    public Integer getAmbienteAndar() {
        return ambienteAndar;
    }

    public void setAmbienteAndar(Integer ambienteAndar) {
        this.ambienteAndar = ambienteAndar;
    }

    public String getAmbienteTipo() {
        return ambienteTipo;
    }

    public void setAmbienteTipo(String ambienteTipo) {
        this.ambienteTipo = ambienteTipo;
    }

    public Integer getAmbienteNumeroPcs() {
        return ambienteNumeroPcs;
    }

    public void setAmbienteNumeroPcs(Integer ambienteNumeroPcs) {
        this.ambienteNumeroPcs = ambienteNumeroPcs;
    }

    public Integer getAmbienteCapacidade() {
        return ambienteCapacidade;
    }

    public void setAmbienteCapacidade(Integer ambienteCapacidade) {
        this.ambienteCapacidade = ambienteCapacidade;
    }

    public Integer getAmbienteStatus() {
        return ambienteStatus;
    }

    public void setAmbienteStatus(Integer ambienteStatus) {
        this.ambienteStatus = ambienteStatus;
    }

    public List<DiasSemAlocacao> getDiasSemAlocacao() {
        return diasSemAlocacao;
    }

    public void setDiasSemAlocacao(List<DiasSemAlocacao> diasSemAlocacao) {
        this.diasSemAlocacao = diasSemAlocacao;
    }

    public List<PlanejamentoAlocacao> getPlanejamentos() {
        return planejamentos;
    }

    public void setPlanejamentos(List<PlanejamentoAlocacao> planejamentos) {
        this.planejamentos = planejamentos;
    }

    public List<RegistroUtilizacaoAmbiente> getRegistros() {
        return registros;
    }

    public void setRegistros(List<RegistroUtilizacaoAmbiente> registros) {
        this.registros = registros;
    }
}

