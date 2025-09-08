package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "dias_sem_alocacao")
public class DiasSemAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer diasSemAlocacaoId;

    private LocalDate diasSemAlocacaoData;
    private Integer diasSemAlocacaoDiaSemana;
    private LocalTime diasSemAlocacaoHorarioInicio;
    private LocalTime diasSemAlocacaoHorarioFim;
    private Integer diasSemAlocacaoStatus;

    @ManyToOne
    @JoinColumn(name = "ambiente_id")
    private Ambiente ambiente;

    public Integer getDiasSemAlocacaoId() {
        return diasSemAlocacaoId;
    }

    public void setDiasSemAlocacaoId(Integer diasSemAlocacaoId) {
        this.diasSemAlocacaoId = diasSemAlocacaoId;
    }

    public LocalDate getDiasSemAlocacaoData() {
        return diasSemAlocacaoData;
    }

    public void setDiasSemAlocacaoData(LocalDate diasSemAlocacaoData) {
        this.diasSemAlocacaoData = diasSemAlocacaoData;
    }

    public Integer getDiasSemAlocacaoDiaSemana() {
        return diasSemAlocacaoDiaSemana;
    }

    public void setDiasSemAlocacaoDiaSemana(Integer diasSemAlocacaoDiaSemana) {
        this.diasSemAlocacaoDiaSemana = diasSemAlocacaoDiaSemana;
    }

    public LocalTime getDiasSemAlocacaoHorarioInicio() {
        return diasSemAlocacaoHorarioInicio;
    }

    public void setDiasSemAlocacaoHorarioInicio(LocalTime diasSemAlocacaoHorarioInicio) {
        this.diasSemAlocacaoHorarioInicio = diasSemAlocacaoHorarioInicio;
    }

    public LocalTime getDiasSemAlocacaoHorarioFim() {
        return diasSemAlocacaoHorarioFim;
    }

    public void setDiasSemAlocacaoHorarioFim(LocalTime diasSemAlocacaoHorarioFim) {
        this.diasSemAlocacaoHorarioFim = diasSemAlocacaoHorarioFim;
    }

    public Integer getDiasSemAlocacaoStatus() {
        return diasSemAlocacaoStatus;
    }

    public void setDiasSemAlocacaoStatus(Integer diasSemAlocacaoStatus) {
        this.diasSemAlocacaoStatus = diasSemAlocacaoStatus;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }
}
