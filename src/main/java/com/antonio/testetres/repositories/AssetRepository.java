package com.antonio.testetres.repositories;

import com.antonio.testetres.entities.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, Long> {


    boolean existsBySymbol(String symbol);
}
