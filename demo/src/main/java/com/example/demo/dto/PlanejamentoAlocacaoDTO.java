package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record PlanejamentoAlocacaoDTO(
        Integer id,
        LocalDate data,
        LocalTime horaInicio,
        LocalTime horaFim,
        String observacao,
        Integer status,
        Integer ambienteId,
        Integer usuarioId,
        Integer reservaAlocacaoId
) { }
