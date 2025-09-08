package com.example.demo.dto;

public record AmbienteDTO(
        Integer id,
        String descricao,
        Integer andar,
        String tipo,
        Integer numeroPcs,
        Integer capacidade,
        Integer status
) { }
