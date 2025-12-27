package com.example.raipos.service;

import com.example.raipos.model.Inventory;
import com.example.raipos.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    // deducts stocks; if an error happens, rollback.
    @Transactional
    public void deductStock(String sku, int quantityRequested) {
        Inventory inventory = inventoryRepository.findByProductSku(sku)
                .orElseThrow(() -> new RuntimeException("Product not found in inventory: " + sku));

        if (inventory.getQuantity() < quantityRequested) {
            throw new RuntimeException("Insufficient stock for product: " + sku);
        }

        inventory.setQuantity(inventory.getQuantity() - quantityRequested);

        // save and check version
        inventoryRepository.save(inventory);
    }
}