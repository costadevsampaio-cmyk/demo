package com.example.demo.dto;

public record UsuarioDTO(
        Integer id,
        String nome,
        String matricula,
        Integer tipo,
        Integer status
) { }
