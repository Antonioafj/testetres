package com.antonio.testetres.repositories;

import com.antonio.testetres.entities.Account;
import com.antonio.testetres.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
