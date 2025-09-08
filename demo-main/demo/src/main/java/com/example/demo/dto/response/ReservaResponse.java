package com.example.demo.dto.response;

import java.time.LocalDateTime;

public record ReservaResponse(
        Long id,
        LocalDateTime inicio,
        LocalDateTime fim,
        String reservadoPara,
        Long salaId
) {
}
