package com.bnppf.books.pricing;

import java.math.BigDecimal;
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
        int totalBooks = quantities.stream()
                .mapToInt(Integer::intValue)
                .sum();

        BigDecimal discount = discountPolicy.discountFor(quantities.size());

        return unitPrice.multiply(BigDecimal.valueOf(totalBooks))
                .multiply(BigDecimal.ONE.subtract(discount))
                .setScale(MONEY_SCALE);
    }
}