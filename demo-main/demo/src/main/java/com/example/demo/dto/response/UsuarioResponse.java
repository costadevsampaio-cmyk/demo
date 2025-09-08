package com.example.demo.dto.response;

public record UsuarioResponse(
        Integer id,
        String nome,
        String matricula,
        Integer tipo,
        Integer status
) {
}
