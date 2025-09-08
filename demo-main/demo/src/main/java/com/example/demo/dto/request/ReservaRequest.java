package com.example.demo.dto.request;

import java.time.LocalDateTime;

public record ReservaRequest(
        LocalDateTime inicio,
        LocalDateTime fim,
        String reservadoPara,
        Long salaId
) {
}
