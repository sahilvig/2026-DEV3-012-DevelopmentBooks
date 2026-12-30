package com.bnppf.books.pricing;

import java.math.BigDecimal;

class DiscountPolicy {

    BigDecimal discountFor(int differentBooks) {
        return switch (differentBooks) {
            case 2 -> new BigDecimal("0.05");
            case 3 -> new BigDecimal("0.10");
            case 4 -> new BigDecimal("0.20");
            case 5 -> new BigDecimal("0.25");
            default -> BigDecimal.ZERO;
        };
    }
}