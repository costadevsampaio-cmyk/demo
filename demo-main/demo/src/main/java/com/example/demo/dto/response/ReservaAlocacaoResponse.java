package com.example.demo.dto.response;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaAlocacaoResponse(
        Integer id,
        String justificativa,
        LocalDate data,
        LocalTime horaInicio,
        LocalTime horaFim,
        Integer status,
        Integer usuarioId
) {
}
