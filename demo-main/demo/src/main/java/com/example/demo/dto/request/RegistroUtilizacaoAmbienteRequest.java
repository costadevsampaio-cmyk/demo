package com.example.demo.dto.request;

import java.time.LocalDateTime;

public record RegistroUtilizacaoAmbienteRequest(
        LocalDateTime horaEntrada,
        LocalDateTime horaSaida,
        Integer status,
        String observacao,
        Integer planejamentoAlocacaoId,
        Integer usuarioRetiradaId,
        Integer usuarioDevolucaoId,
        Integer ambienteId
) {
}
