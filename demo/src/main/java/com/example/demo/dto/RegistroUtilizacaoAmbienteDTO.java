package com.example.demo.dto;

import java.time.LocalDateTime;

public record RegistroUtilizacaoAmbienteDTO(
        Integer id,
        LocalDateTime horaEntrada,
        LocalDateTime horaSaida,
        Integer status,
        String observacao,
        Integer planejamentoAlocacaoId,
        Integer usuarioRetiradaId,
        Integer usuarioDevolucaoId,
        Integer ambienteId
) { }
