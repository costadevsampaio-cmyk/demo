package com.example.demo.dto.response;

import java.time.LocalDate;
import java.time.LocalTime;

public record DiasSemAlocacaoResponse(
        Integer id,
        LocalDate data,
        Integer diaSemana,
        LocalTime horarioInicio,
        LocalTime horarioFim,
        Integer status,
        Integer ambienteId
) {
}
