package com.example.raipos.controller;

import com.example.raipos.dto.SaleRequest;
import com.example.raipos.model.Sale;
import com.example.raipos.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sales")
@RequiredArgsConstructor
public class SaleController {

    private final SaleService saleService;

    @PostMapping("/checkout")
    public ResponseEntity<Sale> checkout(@RequestBody SaleRequest request) {
        Sale sale = saleService.processSale(request);
        return ResponseEntity.ok(sale);
    }
}