package com.bnppf.books.api;

import com.bnppf.books.pricing.BasketItem;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record PricingItemRequest(

        @NotBlank(message = "Book title cannot be empty")
        String title,

        @NotNull(message = "Quantity is required")
        @PositiveOrZero(message = "Quantity cannot be negative")
        @Digits(integer = PricingItemRequest.MAX_QUANTITY_DIGITS, fraction = 0,
                message = "Quantity must be a whole number")
        BigDecimal quantity
) {
    static final int MAX_QUANTITY_DIGITS = 3;

    BasketItem toBasketItem() {
        return new BasketItem(title, quantity.intValueExact());
    }
}
