package com.antonio.testetres.dtos;

import com.antonio.testetres.enums.AssetType;

public record AssetDTO(
        String symbol,

         AssetType type
) {
}
