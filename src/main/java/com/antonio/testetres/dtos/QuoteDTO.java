package com.antonio.testetres.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record QuoteDTO(
         Long assetId,

         BigDecimal price

) {
}
