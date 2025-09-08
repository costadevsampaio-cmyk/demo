package com.example.demo.dto.response;

import java.time.LocalDate;
import java.time.LocalTime;

public record PlanejamentoAlocacaoResponse(
        Integer id,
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
