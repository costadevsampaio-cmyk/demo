package com.example.demo.dto.response;

import java.time.LocalDateTime;

public record RegistroUtilizacaoAmbienteResponse(
        Integer id,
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
