package com.antonio.testetres.repositories;

import com.antonio.testetres.entities.Account;
import com.antonio.testetres.entities.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, Long> {
}
