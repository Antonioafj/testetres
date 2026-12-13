package com.antonio.testetres.services;


import com.antonio.testetres.dtos.QuoteDTO;
import com.antonio.testetres.dtos.QuoteResponseDTO;
import com.antonio.testetres.entities.Asset;
import com.antonio.testetres.entities.Quote;
import com.antonio.testetres.repositories.AssetRepository;
import com.antonio.testetres.repositories.QuoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class QuoteService {

    private final AssetRepository assetRepository;

    @Transactional
    public QuoteResponseDTO updatedQuote(QuoteDTO quoteDTO){

        Asset asset = assetRepository.findById(quoteDTO.assetId()).orElseThrow();

        Quote quote = asset.getQuote() ;

        quote.setPrice(quoteDTO.price());
        quote.setUpdatedAt(LocalDateTime.now());

        return new QuoteResponseDTO(quote.getId(),
                quote.getAsset().getSymbol(),
                quote.getPrice(),
                quote.getUpdatedAt());
    }
}
