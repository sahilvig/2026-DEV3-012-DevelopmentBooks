package com.bnppf.books.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record PricingRequest(
        @NotEmpty(message = "Basket must contain at least one item")
        List<@Valid PricingItemRequest> items
) {
}