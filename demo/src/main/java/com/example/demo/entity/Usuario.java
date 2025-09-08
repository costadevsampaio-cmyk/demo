package com.example.demo.entity;


import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer usuarioId;

    private String usuarioNome;
    private String usuarioMatricula;
    private Integer usuarioTipo;
    private Integer usuarioStatus;
    private LocalDateTime usuarioLogDataCriacao;

    @ManyToOne
    @JoinColumn(name = "usuario_lod_responsavel_id")
    private Usuario responsavel;

    @OneToMany(mappedBy = "responsavel")
    private List<Usuario> subordinados;

    @OneToMany(mappedBy = "usuario")
    private List<ReservaAlocacao> reservasAlocacao;

    @OneToMany(mappedBy = "usuario")
    private List<PlanejamentoAlocacao> planejamentos;

    @OneToMany(mappedBy = "usuarioRetirada")
    private List<RegistroUtilizacaoAmbiente> registrosRetirada;

    @OneToMany(mappedBy = "usuarioDevolucao")
    private List<RegistroUtilizacaoAmbiente> registrosDevolucao;

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public void setUsuarioNome(String usuarioNome) {
        this.usuarioNome = usuarioNome;
    }

    public String getUsuarioMatricula() {
        return usuarioMatricula;
    }

    public void setUsuarioMatricula(String usuarioMatricula) {
        this.usuarioMatricula = usuarioMatricula;
    }

    public Integer getUsuarioTipo() {
        return usuarioTipo;
    }

    public void setUsuarioTipo(Integer usuarioTipo) {
        this.usuarioTipo = usuarioTipo;
    }

    public Integer getUsuarioStatus() {
        return usuarioStatus;
    }

    public void setUsuarioStatus(Integer usuarioStatus) {
        this.usuarioStatus = usuarioStatus;
    }

    public LocalDateTime getUsuarioLogDataCriacao() {
        return usuarioLogDataCriacao;
    }

    public void setUsuarioLogDataCriacao(LocalDateTime usuarioLogDataCriacao) {
        this.usuarioLogDataCriacao = usuarioLogDataCriacao;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Usuario responsavel) {
        this.responsavel = responsavel;
    }

    public List<Usuario> getSubordinados() {
        return subordinados;
    }

    public void setSubordinados(List<Usuario> subordinados) {
        this.subordinados = subordinados;
    }

    public List<ReservaAlocacao> getReservasAlocacao() {
        return reservasAlocacao;
    }

    public void setReservasAlocacao(List<ReservaAlocacao> reservasAlocacao) {
        this.reservasAlocacao = reservasAlocacao;
    }

    public List<PlanejamentoAlocacao> getPlanejamentos() {
        return planejamentos;
    }

    public void setPlanejamentos(List<PlanejamentoAlocacao> planejamentos) {
        this.planejamentos = planejamentos;
    }

    public List<RegistroUtilizacaoAmbiente> getRegistrosRetirada() {
        return registrosRetirada;
    }

    public void setRegistrosRetirada(List<RegistroUtilizacaoAmbiente> registrosRetirada) {
        this.registrosRetirada = registrosRetirada;
    }

    public List<RegistroUtilizacaoAmbiente> getRegistrosDevolucao() {
        return registrosDevolucao;
    }

    public void setRegistrosDevolucao(List<RegistroUtilizacaoAmbiente> registrosDevolucao) {
        this.registrosDevolucao = registrosDevolucao;
    }
}

