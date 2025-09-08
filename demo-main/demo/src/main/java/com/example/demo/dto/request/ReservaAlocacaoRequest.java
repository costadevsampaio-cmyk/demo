package com.example.demo.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaAlocacaoRequest(
        String justificativa,
        LocalDate data,
        LocalTime horaInicio,
        LocalTime horaFim,
        Integer status,
        Integer usuarioId
) {
}
