package com.bnppf.books.api;

import com.bnppf.books.service.PricingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/pricing")
public class PricingController {

    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @PostMapping
    public ResponseEntity<PricingResponse> calculatePrice(
            @Valid @RequestBody PricingRequest request) {
        Map<String, Integer> basket = new LinkedHashMap<>();
        for (PricingItemRequest item : request.items()) {
            int quantity = item.quantity().intValueExact();

            if (basket.putIfAbsent(item.title(), quantity) != null) {
                throw new IllegalArgumentException(
                        "Duplicate book title: " + item.title());
            }
        }
        BigDecimal totalPrice = pricingService.calculate(basket);
        return ResponseEntity.ok(
                new PricingResponse(totalPrice, "EUR"));
    }
}