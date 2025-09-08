package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_utilizacao_ambiente")
public class RegistroUtilizacaoAmbiente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer registroUtilizacaoAmbienteId;

    private LocalDateTime registroUtilizacaoAmbienteHoraEntrada;
    private LocalDateTime registroUtilizacaoAmbienteHoraSaida;
    private Integer registroUtilizacaoAmbienteStatus;
    private String registroUtilizacaoAmbienteObservacao;

    @ManyToOne
    @JoinColumn(name = "planejamento_alocacao_id")
    private PlanejamentoAlocacao planejamentoAlocacao;

    @ManyToOne
    @JoinColumn(name = "usuario_id_retirada")
    private Usuario usuarioRetirada;

    @ManyToOne
    @JoinColumn(name = "usuario_id_devolucao")
    private Usuario usuarioDevolucao;

    @ManyToOne
    @JoinColumn(name = "ambiente_id")
    private Ambiente ambiente;

    public Integer getRegistroUtilizacaoAmbienteId() {
        return registroUtilizacaoAmbienteId;
    }

    public void setRegistroUtilizacaoAmbienteId(Integer registroUtilizacaoAmbienteId) {
        this.registroUtilizacaoAmbienteId = registroUtilizacaoAmbienteId;
    }

    public LocalDateTime getRegistroUtilizacaoAmbienteHoraEntrada() {
        return registroUtilizacaoAmbienteHoraEntrada;
    }

    public void setRegistroUtilizacaoAmbienteHoraEntrada(LocalDateTime registroUtilizacaoAmbienteHoraEntrada) {
        this.registroUtilizacaoAmbienteHoraEntrada = registroUtilizacaoAmbienteHoraEntrada;
    }

    public LocalDateTime getRegistroUtilizacaoAmbienteHoraSaida() {
        return registroUtilizacaoAmbienteHoraSaida;
    }

    public void setRegistroUtilizacaoAmbienteHoraSaida(LocalDateTime registroUtilizacaoAmbienteHoraSaida) {
        this.registroUtilizacaoAmbienteHoraSaida = registroUtilizacaoAmbienteHoraSaida;
    }

    public Integer getRegistroUtilizacaoAmbienteStatus() {
        return registroUtilizacaoAmbienteStatus;
    }

    public void setRegistroUtilizacaoAmbienteStatus(Integer registroUtilizacaoAmbienteStatus) {
        this.registroUtilizacaoAmbienteStatus = registroUtilizacaoAmbienteStatus;
    }

    public String getRegistroUtilizacaoAmbienteObservacao() {
        return registroUtilizacaoAmbienteObservacao;
    }

    public void setRegistroUtilizacaoAmbienteObservacao(String registroUtilizacaoAmbienteObservacao) {
        this.registroUtilizacaoAmbienteObservacao = registroUtilizacaoAmbienteObservacao;
    }

    public PlanejamentoAlocacao getPlanejamentoAlocacao() {
        return planejamentoAlocacao;
    }

    public void setPlanejamentoAlocacao(PlanejamentoAlocacao planejamentoAlocacao) {
        this.planejamentoAlocacao = planejamentoAlocacao;
    }

    public Usuario getUsuarioRetirada() {
        return usuarioRetirada;
    }

    public void setUsuarioRetirada(Usuario usuarioRetirada) {
        this.usuarioRetirada = usuarioRetirada;
    }

    public Usuario getUsuarioDevolucao() {
        return usuarioDevolucao;
    }

    public void setUsuarioDevolucao(Usuario usuarioDevolucao) {
        this.usuarioDevolucao = usuarioDevolucao;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }
}
