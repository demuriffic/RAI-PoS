package com.example.raipos.service;

import com.example.raipos.dto.SaleRequest;
import com.example.raipos.model.Sale;
import com.example.raipos.model.Product;
import com.example.raipos.repository.ProductRepository;
import com.example.raipos.repository.SaleRepository;
import com.example.raipos.service.payment.PaymentStrategy;
import com.example.raipos.service.payment.PaymentStrategyFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final ProductRepository productRepository;
    private final SaleRepository saleRepository;
    private final InventoryService inventoryService;
    private final PaymentStrategyFactory paymentFactory;

    // rollback database if anything fails here
    @Transactional
    public Sale processSale(SaleRequest request) {
        BigDecimal totalAmount = BigDecimal.ZERO;

        // 1. Calculate Total & Deduct Stock
        for (SaleRequest.ItemRequest item : request.getItems()) {
            // Security Check: Always fetch price from DB
            Product product = productRepository.findBySku(item.getSku())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + item.getSku()));

            BigDecimal lineTotal = product.getPrice().multiply(new BigDecimal(item.getQuantity()));
            totalAmount = totalAmount.add(lineTotal);

            // This will throw exception if stock is too low or locked by another thread
            inventoryService.deductStock(item.getSku(), item.getQuantity());
        }

        // 2. Process Payment
        // Using the Factory to pick the right strategy (Cash vs Card)
        PaymentStrategy strategy = paymentFactory.getStrategy(request.getPaymentMethod());
        strategy.process(totalAmount);

        // 3. Record the Sale
        Sale sale = new Sale();
        sale.setTotalAmount(totalAmount);
        sale.setPaymentMethod(request.getPaymentMethod());
        sale.setTransactionDate(LocalDateTime.now());

        return saleRepository.save(sale);
    }
}