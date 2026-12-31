package com.bnppf.books.api;

import java.math.BigDecimal;

public record PricingResponse(
        BigDecimal totalPrice,
        String currency
) {
}