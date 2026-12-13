package com.antonio.testetres.repositories;

import com.antonio.testetres.entities.Quote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuoteRepository extends JpaRepository<Quote, Long> {
}
