package com.example.raipos.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductRequest {
    private String sku;
    private String name;
    private BigDecimal price;
    private String description;
    private int initialStock; // Convenience: Add stock when creating product
}