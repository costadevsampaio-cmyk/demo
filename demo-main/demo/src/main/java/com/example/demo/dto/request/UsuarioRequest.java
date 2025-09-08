package com.example.demo.dto.request;

public record UsuarioRequest(
        String nome,
        String matricula,
        Integer tipo,
        Integer status
) {
}
