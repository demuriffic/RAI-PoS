package com.example.raipos.repository;

import com.example.raipos.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    // spring boot does its stuff here
}