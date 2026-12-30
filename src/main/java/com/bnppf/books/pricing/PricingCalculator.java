package com.bnppf.books.pricing;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PricingCalculator {

    private static final int MONEY_SCALE = 2;

    private final BigDecimal unitPrice;
    private final DiscountPolicy discountPolicy;

    public PricingCalculator(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        this.discountPolicy = new DiscountPolicy();
    }

    public BigDecimal calculate(List<Integer> quantities) {
        return calculateCheapestPrice(quantities);
    }

    private BigDecimal calculateCheapestPrice(List<Integer> quantities) {
        List<Integer> remaining = quantities.stream()
                .filter(quantity -> quantity > 0)
                .sorted(Comparator.reverseOrder())
                .toList();

        if (remaining.isEmpty()) {
            return BigDecimal.ZERO.setScale(MONEY_SCALE);
        }

        BigDecimal cheapestPrice = null;

        int maxSetSize = Math.min(remaining.size(), 5);

        for (int setSize = 1; setSize <= maxSetSize; setSize++) {
            List<Integer> nextQuantities = new ArrayList<>(remaining);

            for (int i = 0; i < setSize; i++) {
                nextQuantities.set(i, nextQuantities.get(i) - 1);
            }

            BigDecimal setPrice = unitPrice
                    .multiply(BigDecimal.valueOf(setSize))
                    .multiply(BigDecimal.ONE.subtract(discountPolicy.discountFor(setSize)))
                    .setScale(MONEY_SCALE);

            BigDecimal totalPrice = setPrice.add(calculateCheapestPrice(nextQuantities));

            if (cheapestPrice == null || totalPrice.compareTo(cheapestPrice) < 0) {
                cheapestPrice = totalPrice;
            }
        }

        return cheapestPrice;
    }
}