package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record DiasSemAlocacaoDTO(
        Integer id,
        LocalDate data,
        Integer diaSemana,
        LocalTime horarioInicio,
        LocalTime horarioFim,
        Integer status,
        Integer ambienteId
) { }
