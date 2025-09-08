package com.example.demo.dto.response;

public record AmbienteResponse(
        Integer id,
        String descricao,
        Integer andar,
        String tipo,
        Integer numeroPcs,
        Integer capacidade,
        Integer status
) {
}
