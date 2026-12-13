package com.antonio.testetres.repositories;

import com.antonio.testetres.entities.Account;
import com.antonio.testetres.entities.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository extends JpaRepository<Position, Long> {
}
