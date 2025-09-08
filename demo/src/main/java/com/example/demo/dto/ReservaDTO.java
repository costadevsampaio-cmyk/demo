package com.example.demo.dto;

import java.time.LocalDateTime;

public record ReservaDTO(
        Long id,
        LocalDateTime inicio,
        LocalDateTime fim,
        String reservadoPara,
        Long salaId
) { }
