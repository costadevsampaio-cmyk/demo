package com.example.demo.dto.response;

public record SalaResponse(
        Long id,
        String bloco,
        Integer capacidade,
        String nome
) {
}
