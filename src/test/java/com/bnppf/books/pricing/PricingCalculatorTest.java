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

    @Test
    void shouldNotApplyDiscountWhenBuyingTwoCopiesOfTheSameBook() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(2));
        assertEquals(new BigDecimal("100.00"), actualPrice);
    }

    @Test
    void shouldApplyFivePercentDiscountWhenBuyingTwoDifferentBooksWithRepeatedCopies() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(2, 1));
        assertEquals(new BigDecimal("145.00"), actualPrice);
    }

    @Test
    void shouldApplyFivePercentDiscountWhenBuyingTwoDifferentBooksWithThreeCopies() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(2, 2));
        assertEquals(new BigDecimal("190.00"), actualPrice);
    }

    @Test
    void shouldCalculatePriceUsingDifferentDiscountSetsForRepeatedBooks() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(2, 2, 1));
        assertEquals(new BigDecimal("230.00"), actualPrice);
    }

    @Test
    void shouldChooseTwoSetsOfFourInsteadOfSetsOfFiveAndThree() {
        // Grouping into 5 + 3 costs €322.50.
        // Grouping into 4 + 4 costs €320.00.
        // The calculator must choose the cheapest grouping.
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(2, 2, 2, 1, 1));
        assertEquals(new BigDecimal("320.00"), actualPrice);
    }

    @Test
    void shouldReturnSamePriceRegardlessOfBookQuantityOrder() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));

        BigDecimal firstPrice = calculator.calculate(List.of(2, 1, 1));
        BigDecimal secondPrice = calculator.calculate(List.of(1, 2, 1));

        assertEquals(firstPrice, secondPrice);
        assertEquals(new BigDecimal("185.00"), firstPrice);
    }

    @Test
    void shouldIgnoreBooksWithZeroQuantity() {
        PricingCalculator calculator = new PricingCalculator(new BigDecimal("50.00"));
        BigDecimal actualPrice = calculator.calculate(List.of(1, 0, 1));
        assertEquals(new BigDecimal("95.00"), actualPrice);
    }

}
