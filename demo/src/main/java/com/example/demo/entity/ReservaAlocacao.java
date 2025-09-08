package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "reserva_alocacao")
public class ReservaAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reservaAlocacaoId;

    private String reservaAlocacaoJustificativa;
    private LocalDate reservaAlocacaoData;
    private LocalTime reservaAlocacaoHoraInicio;
    private LocalTime reservaAlocacaoHoraFim;
    private Integer reservaAlocacaoStatus;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(mappedBy = "reservaAlocacao")
    private List<PlanejamentoAlocacao> planejamentos;

    public Integer getReservaAlocacaoId() {
        return reservaAlocacaoId;
    }

    public void setReservaAlocacaoId(Integer reservaAlocacaoId) {
        this.reservaAlocacaoId = reservaAlocacaoId;
    }

    public String getReservaAlocacaoJustificativa() {
        return reservaAlocacaoJustificativa;
    }

    public void setReservaAlocacaoJustificativa(String reservaAlocacaoJustificativa) {
        this.reservaAlocacaoJustificativa = reservaAlocacaoJustificativa;
    }

    public LocalDate getReservaAlocacaoData() {
        return reservaAlocacaoData;
    }

    public void setReservaAlocacaoData(LocalDate reservaAlocacaoData) {
        this.reservaAlocacaoData = reservaAlocacaoData;
    }

    public LocalTime getReservaAlocacaoHoraInicio() {
        return reservaAlocacaoHoraInicio;
    }

    public void setReservaAlocacaoHoraInicio(LocalTime reservaAlocacaoHoraInicio) {
        this.reservaAlocacaoHoraInicio = reservaAlocacaoHoraInicio;
    }

    public LocalTime getReservaAlocacaoHoraFim() {
        return reservaAlocacaoHoraFim;
    }

    public void setReservaAlocacaoHoraFim(LocalTime reservaAlocacaoHoraFim) {
        this.reservaAlocacaoHoraFim = reservaAlocacaoHoraFim;
    }

    public Integer getReservaAlocacaoStatus() {
        return reservaAlocacaoStatus;
    }

    public void setReservaAlocacaoStatus(Integer reservaAlocacaoStatus) {
        this.reservaAlocacaoStatus = reservaAlocacaoStatus;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<PlanejamentoAlocacao> getPlanejamentos() {
        return planejamentos;
    }

    public void setPlanejamentos(List<PlanejamentoAlocacao> planejamentos) {
        this.planejamentos = planejamentos;
    }
}
