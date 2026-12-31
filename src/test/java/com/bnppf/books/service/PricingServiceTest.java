package com.bnppf.books.service;

import com.bnppf.books.pricing.DiscountPolicy;
import com.bnppf.books.pricing.PricingCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PricingServiceTest {

    private final PricingCalculator calculator = createCalculator();

    private final PricingService pricingService =
            new PricingService(
                    Set.of("Clean Code", "Clean Architecture"),
                    calculator,
                    20,
                    100);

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
    void shouldRejectBookTitlesWithCasingNotInCatalogue() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> pricingService.calculate(Map.of("clean Code", 1)));

        assertEquals("Unknown book title: clean Code", exception.getMessage());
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

    @Test
    void shouldAcceptExactlyTheMaximumCopiesOfOneTitle() {
        BigDecimal actualPrice = pricingService.calculate(Map.of("Clean Code", 20));

        assertEquals(new BigDecimal("1000.00"), actualPrice);
    }

    @Test
    void shouldRejectOneCopyOverTheTitleLimit() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> pricingService.calculate(Map.of("Clean Code", 21)));

        assertEquals("Maximum copies per title exceeded: Clean Code", exception.getMessage());
    }

    @Test
    void shouldAcceptExactlyTheMaximumTotalCopies() {
        BigDecimal actualPrice = serviceLimitedToThreeCopies().calculate(
                Map.of("Clean Code", 2, "Clean Architecture", 1));

        assertEquals(new BigDecimal("145.00"), actualPrice);
    }

    @Test
    void shouldRejectOneCopyOverTheTotalLimit() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> serviceLimitedToThreeCopies().calculate(
                        Map.of("Clean Code", 2, "Clean Architecture", 2)));

        assertEquals("Maximum total basket quantity exceeded", exception.getMessage());
    }

    private PricingService serviceLimitedToThreeCopies() {
        return new PricingService(Set.of("Clean Code", "Clean Architecture"), calculator, 2, 3);
    }

    private PricingCalculator createCalculator() {
        return new PricingCalculator(
                new BigDecimal("50.00"),
                new DiscountPolicy(Map.of(
                        2, new BigDecimal("0.05"),
                        3, new BigDecimal("0.10"),
                        4, new BigDecimal("0.20"),
                        5, new BigDecimal("0.25")
                )));
    }
}