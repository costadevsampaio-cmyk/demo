package com.example.demo.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

public record DiasSemAlocacaoRequest(
        LocalDate data,
        Integer diaSemana,
        LocalTime horarioInicio,
        LocalTime horarioFim,
        Integer status,
        Integer ambienteId
) {
}
