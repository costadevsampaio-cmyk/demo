package com.example.demo.dto.request;

public record AmbienteRequest(
        String descricao,
        Integer andar,
        String tipo,
        Integer numeroPcs,
        Integer capacidade,
        Integer status
) {
}
