package com.bnppf.books.pricing;

import java.math.BigDecimal;
import java.util.List;

public class PricingCalculator {

    private static final int MONEY_SCALE = 2;

    private final BigDecimal unitPrice;

    public PricingCalculator(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal calculate(List<Integer> quantities) {
        int totalBooks = quantities.stream()
                .mapToInt(Integer::intValue)
                .sum();

        return calculateFullPrice(totalBooks);
    }

    private BigDecimal calculateFullPrice(int totalBooks) {
        return unitPrice.multiply(BigDecimal.valueOf(totalBooks))
                .setScale(MONEY_SCALE);
    }
}