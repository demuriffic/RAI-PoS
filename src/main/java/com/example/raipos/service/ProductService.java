package com.example.raipos.service;

import com.example.raipos.dto.ProductRequest;
import com.example.raipos.model.Inventory;
import com.example.raipos.model.Product;
import com.example.raipos.repository.InventoryRepository;
import com.example.raipos.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    // --- CREATE ---
    @Transactional
    public Product addProduct(ProductRequest request) {
        if (productRepository.existsBySku(request.getSku())) {
            throw new IllegalArgumentException("Product with SKU " + request.getSku() + " already exists.");
        }

        Product product = new Product();
        product.setSku(request.getSku());
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        Product savedProduct = productRepository.save(product);

        Inventory inventory = new Inventory();
        inventory.setProduct(savedProduct);
        inventory.setQuantity(request.getInitialStock());
        inventoryRepository.save(inventory);

        return savedProduct;
    }

    // --- READ (Get All) ---
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // --- READ (Get One) ---
    public Product getProduct(String sku) {
        return productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Product not found: " + sku));
    }

    // --- UPDATE ---
    @Transactional
    public Product updateProduct(String sku, ProductRequest request) {
        Product product = getProduct(sku);

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());

        return productRepository.save(product);
    }

    // --- DELETE ---
    @Transactional
    public void deleteProduct(String sku) {
        Product product = getProduct(sku);

        // FIX: Use findByProductSku instead of findByProduct
        inventoryRepository.findByProductSku(sku).ifPresent(inventoryRepository::delete);

        productRepository.delete(product);
    }
}