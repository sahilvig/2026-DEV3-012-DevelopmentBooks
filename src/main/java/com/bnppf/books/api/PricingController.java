package com.bnppf.books.api;

import com.bnppf.books.service.PricingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/pricing")
@Tag(name = "Pricing", description = "Book basket pricing operations")
public class PricingController {

    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @Operation(
            summary = "Calculate basket price",
            description = """
                Calculates the cheapest valid price for the supplied book quantities.

                Send the request body as JSON.
                Set Content-Type to application/json.
                """
    )
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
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