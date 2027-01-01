package com.bnppf.books.pricing;

import java.math.BigDecimal;
import java.util.Map;

public class DiscountPolicy {

    private static final int SINGLE_BOOK_SET = 1;

    private final Map<Integer, BigDecimal> discounts;

    public DiscountPolicy(Map<Integer, BigDecimal> discounts) {
        this.discounts = Map.copyOf(discounts);
    }

    BigDecimal discountFor(int numberOfDifferentBooks) {
        return discounts.getOrDefault(numberOfDifferentBooks, BigDecimal.ZERO);
    }

    int maximumSetSize() {
        return discounts.keySet().stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(SINGLE_BOOK_SET);
    }
}