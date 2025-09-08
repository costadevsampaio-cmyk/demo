package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaAlocacaoDTO(
        Integer id,
        String justificativa,
        LocalDate data,
        LocalTime horaInicio,
        LocalTime horaFim,
        Integer status,
        Integer usuarioId
) { }
