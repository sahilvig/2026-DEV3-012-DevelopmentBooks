package com.bnppf.books.pricing;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PricingCalculatorTest {

    @Test
    void shouldReturnZeroForEmptyBasket() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of());
        assertEquals(new BigDecimal("0.00"), actualPrice);
    }

    @Test
    void shouldReturnFullPriceForOneBook() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(1));
        assertEquals(new BigDecimal("50.00"), actualPrice);
    }

    @Test
    void shouldApplyFivePercentDiscountForTwoDifferentBooks() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(1, 1));
        assertEquals(new BigDecimal("95.00"), actualPrice);
    }

    @Test
    void shouldApplyTenPercentDiscountForThreeDifferentBooks() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(1, 1, 1));
        assertEquals(new BigDecimal("135.00"), actualPrice);
    }

    @Test
    void shouldApplyTwentyPercentDiscountForFourDifferentBooks() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(1, 1, 1, 1));
        assertEquals(new BigDecimal("160.00"), actualPrice);
    }

    @Test
    void shouldApplyTwentyFivePercentDiscountForFiveDifferentBooks() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(1, 1, 1, 1, 1));
        assertEquals(new BigDecimal("187.50"), actualPrice);
    }
}
