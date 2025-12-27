package com.example.raipos.repository;

import com.example.raipos.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, Long>{
    // finds inventory directly by the product sku
    // inventory has a product field and product has a sku field
    Optional<Inventory> findByProductSku(String sku);
}
