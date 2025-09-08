package com.example.demo.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

public record PlanejamentoAlocacaoRequest(
        LocalDate data,
        LocalTime horaInicio,
        LocalTime horaFim,
        String observacao,
        Integer status,
        Integer ambienteId,
        Integer usuarioId,
        Integer reservaAlocacaoId
) {
}
