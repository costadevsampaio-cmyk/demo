package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "planejamento_alocacao")
public class PlanejamentoAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer planejamentoAlocacaoId;

    private LocalDate planejamentoAlocacaoData;
    private LocalTime planejamentoAlocacaoHoraInicio;
    private LocalTime planejamentoAlocacaoHoraFim;
    private String planejamentoAlocacaoObservacao;
    private Integer planejamentoAlocacaoStatus;

    @ManyToOne
    @JoinColumn(name = "ambiente_id")
    private Ambiente ambiente;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "reserva_alocacao_id")
    private ReservaAlocacao reservaAlocacao;

    @OneToMany(mappedBy = "planejamentoAlocacao")
    private List<RegistroUtilizacaoAmbiente> registros;

    public Integer getPlanejamentoAlocacaoId() {
        return planejamentoAlocacaoId;
    }

    public void setPlanejamentoAlocacaoId(Integer planejamentoAlocacaoId) {
        this.planejamentoAlocacaoId = planejamentoAlocacaoId;
    }

    public LocalDate getPlanejamentoAlocacaoData() {
        return planejamentoAlocacaoData;
    }

    public void setPlanejamentoAlocacaoData(LocalDate planejamentoAlocacaoData) {
        this.planejamentoAlocacaoData = planejamentoAlocacaoData;
    }

    public LocalTime getPlanejamentoAlocacaoHoraInicio() {
        return planejamentoAlocacaoHoraInicio;
    }

    public void setPlanejamentoAlocacaoHoraInicio(LocalTime planejamentoAlocacaoHoraInicio) {
        this.planejamentoAlocacaoHoraInicio = planejamentoAlocacaoHoraInicio;
    }

    public LocalTime getPlanejamentoAlocacaoHoraFim() {
        return planejamentoAlocacaoHoraFim;
    }

    public void setPlanejamentoAlocacaoHoraFim(LocalTime planejamentoAlocacaoHoraFim) {
        this.planejamentoAlocacaoHoraFim = planejamentoAlocacaoHoraFim;
    }

    public String getPlanejamentoAlocacaoObservacao() {
        return planejamentoAlocacaoObservacao;
    }

    public void setPlanejamentoAlocacaoObservacao(String planejamentoAlocacaoObservacao) {
        this.planejamentoAlocacaoObservacao = planejamentoAlocacaoObservacao;
    }

    public Integer getPlanejamentoAlocacaoStatus() {
        return planejamentoAlocacaoStatus;
    }

    public void setPlanejamentoAlocacaoStatus(Integer planejamentoAlocacaoStatus) {
        this.planejamentoAlocacaoStatus = planejamentoAlocacaoStatus;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ReservaAlocacao getReservaAlocacao() {
        return reservaAlocacao;
    }

    public void setReservaAlocacao(ReservaAlocacao reservaAlocacao) {
        this.reservaAlocacao = reservaAlocacao;
    }

    public List<RegistroUtilizacaoAmbiente> getRegistros() {
        return registros;
    }

    public void setRegistros(List<RegistroUtilizacaoAmbiente> registros) {
        this.registros = registros;
    }
}
