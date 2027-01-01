package com.bnppf.books.pricing;

import java.math.BigDecimal;
import java.util.Map;

public final class PricingFixtures {

    private PricingFixtures() {
    }

    public static PricingCalculator calculator() {
        return new PricingCalculator(
                new BigDecimal("50.00"),
                new DiscountPolicy(Map.of(
                        2, new BigDecimal("0.05"),
                        3, new BigDecimal("0.10"),
                        4, new BigDecimal("0.20"),
                        5, new BigDecimal("0.25"))));
    }
}
