package com.bnppf.books.pricing;

import java.math.BigDecimal;
import java.util.List;

public class PricingCalculator {

    private final BigDecimal unitPrice;

    public PricingCalculator(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal calculate(List<Integer> quantities) {
        int totalBooks = quantities.stream()
                .mapToInt(Integer::intValue)
                .sum();

        return unitPrice.multiply(BigDecimal.valueOf(totalBooks))
                .setScale(2);
    }
}