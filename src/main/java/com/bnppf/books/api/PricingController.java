package com.bnppf.books.api;

import com.bnppf.books.pricing.BasketItem;
import com.bnppf.books.service.PricingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pricing")
@Tag(name = "Pricing", description = "Book basket pricing operations")
public class PricingController {

    private static final String CURRENCY = "EUR";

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
        List<BasketItem> basket = request.items().stream()
                .map(PricingItemRequest::toBasketItem)
                .toList();
        return ResponseEntity.ok(
                new PricingResponse(pricingService.calculate(basket), CURRENCY));
    }
}