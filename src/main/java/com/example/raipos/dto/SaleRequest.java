package com.example.raipos.dto;

import com.example.raipos.model.PaymentMethod;
import lombok.Data;
import java.util.List;

@Data
public class SaleRequest {
    private List<ItemRequest> items;
    private PaymentMethod paymentMethod;

    @Data
    public static class ItemRequest {
        private String sku;
        private int quantity;
    }
}