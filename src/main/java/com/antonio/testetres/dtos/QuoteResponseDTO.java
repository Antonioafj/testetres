package com.antonio.testetres.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record QuoteResponseDTO(
        Long id,
        String asset,
        BigDecimal price,
        LocalDateTime updatedAt
) {
}
