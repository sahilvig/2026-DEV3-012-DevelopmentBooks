package com.bnppf.books.pricing;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PricingServiceTest {

    private final PricingCalculator calculator =
            new PricingCalculator(new BigDecimal("50.00"));

    private final PricingService pricingService =
            new PricingService(
                    Set.of("Clean Code", "Clean Architecture"),
                    calculator);

    @Test
    void shouldCalculatePriceForValidBookTitles() {
        BigDecimal actualPrice = pricingService.calculate(
                Map.of("Clean Code", 1, "Clean Architecture", 1));

        assertEquals(new BigDecimal("95.00"), actualPrice);
    }

    @Test
    void shouldRejectUnknownBookTitles() {
        assertThrows(IllegalArgumentException.class,
                () -> pricingService.calculate(
                        Map.of("Unknown Book", 1)));
    }

    @Test
    void shouldRejectNegativeBookQuantities() {
        assertThrows(IllegalArgumentException.class,
                () -> pricingService.calculate(
                        Map.of("Clean Code", -1)));
    }

    @Test
    void shouldIgnoreBooksWithZeroQuantity() {
        BigDecimal actualPrice = pricingService.calculate(
                Map.of("Clean Code", 1, "Clean Architecture", 0));

        assertEquals(new BigDecimal("50.00"), actualPrice);
    }
}