package com.bnppf.books.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record PricingRequest(
        @NotEmpty(message = "Basket must contain at least one item")
        List<@NotNull(message = "Basket item cannot be null") @Valid PricingItemRequest> items
) {
}