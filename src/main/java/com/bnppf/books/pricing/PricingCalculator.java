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

        if (totalBooks == 0) {
            return BigDecimal.ZERO.setScale(MONEY_SCALE);
        }

        BigDecimal discount = switch (quantities.size()) {
            case 1 -> BigDecimal.ZERO;
            case 2 -> new BigDecimal("0.05");
            case 3 -> new BigDecimal("0.10");
            case 4 -> new BigDecimal("0.20");
            case 5 -> new BigDecimal("0.25");
            default -> BigDecimal.ZERO;
        };

        return unitPrice.multiply(BigDecimal.valueOf(totalBooks))
                .multiply(BigDecimal.ONE.subtract(discount))
                .setScale(MONEY_SCALE);
    }

    private BigDecimal calculateFullPrice(int totalBooks) {
        return unitPrice.multiply(BigDecimal.valueOf(totalBooks))
                .setScale(MONEY_SCALE);
    }
}