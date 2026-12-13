package com.antonio.testetres.services;


import com.antonio.testetres.dtos.AssetDTO;
import com.antonio.testetres.dtos.AssetResponseDTO;
import com.antonio.testetres.entities.Asset;
import com.antonio.testetres.repositories.AssetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final AssetRepository assetRepository;

    public AssetResponseDTO createAsset(AssetDTO assetDTO){

        boolean exists = assetRepository.existsBySymbol(assetDTO.symbol());

        if (exists){
            throw new RuntimeException("Asset alredy exists");
        }

        Asset asset = new Asset();
        asset.setSymbol(assetDTO.symbol());
        asset.setType(assetDTO.type()
        );

        Asset assetPersist = assetRepository.save(asset);

        return new AssetResponseDTO(
                assetPersist.getId(),
                assetPersist.getSymbol(),
                assetPersist.getType()
        );
    }

    public AssetResponseDTO getAssetById(Long id){

        Asset asset = assetRepository.getReferenceById(id);

        return  new  AssetResponseDTO(
                asset.getId(),
                asset.getSymbol(),
                asset.getType()
        );

    }

    public Page<AssetResponseDTO> getAllAssets(Pageable pageable){
        Page<Asset> assets = assetRepository.findAll(pageable);
        List<AssetResponseDTO> responseDTOS = new ArrayList<>();

        for (Asset asset : assets.getContent()) {
            responseDTOS.add(new AssetResponseDTO(asset.getId(),
                    asset.getSymbol(),
                    asset.getType()));
        }

        return new PageImpl<>(
                responseDTOS,
                pageable,
                assets.getTotalElements()
        );
    }

    public String deleteAsset(Long id){
        Asset asset = assetRepository.getReferenceById(id);

        assetRepository.delete(asset);

        return "Asset deleted";
    }
}
