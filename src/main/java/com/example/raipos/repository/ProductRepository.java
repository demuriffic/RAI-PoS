package com.example.raipos.repository;

import com.example.raipos.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // check product by barcode / sku
    Optional<Product> findBySku(String sku);

    // check if sku exists
    boolean existsBySku(String sku);

}
