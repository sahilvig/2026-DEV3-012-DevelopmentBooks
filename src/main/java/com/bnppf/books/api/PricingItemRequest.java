package com.bnppf.books.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record PricingItemRequest(

        @NotBlank(message = "Book title cannot be empty")
        String title,

        @NotNull(message = "Quantity is required")
        @DecimalMin(value = "0", message = "Quantity cannot be negative")
        @Digits(integer = 3, fraction = 0,
                message = "Quantity must be a whole number")
        BigDecimal quantity
) {
}