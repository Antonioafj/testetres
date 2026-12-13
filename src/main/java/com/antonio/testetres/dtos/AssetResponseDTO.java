package com.antonio.testetres.dtos;

import com.antonio.testetres.enums.AssetType;

public record AssetResponseDTO(
         Long id,

         String symbol,

         AssetType type

) {
}
