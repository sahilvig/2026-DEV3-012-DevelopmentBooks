package com.bnppf.books.pricing;

import java.math.BigDecimal;
import java.util.List;

public class PricingCalculator {

    private final BigDecimal unitPrice;

    public PricingCalculator(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal calculate(List<Integer> quantities) {
        return BigDecimal.ZERO.setScale(2);
    }
}