package com.bnppf.books.service;

import com.bnppf.books.pricing.BasketItem;
import com.bnppf.books.pricing.BookCatalogue;
import com.bnppf.books.pricing.InvalidBasketException;
import com.bnppf.books.pricing.PricingFixtures;
import com.bnppf.books.validation.BasketValidator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PricingServiceTest {

    private final PricingService pricingService = serviceWithLimits();

    @Test
    void shouldCalculatePriceForValidBookTitles() {
        BigDecimal actualPrice = pricingService.calculate(List.of(
                new BasketItem("Clean Code", 1),
                new BasketItem("Clean Architecture", 1)));

        assertEquals(new BigDecimal("95.00"), actualPrice);
    }

    @Test
    void shouldIgnoreBooksWithZeroQuantity() {
        BigDecimal actualPrice = pricingService.calculate(List.of(
                new BasketItem("Clean Code", 1),
                new BasketItem("Clean Architecture", 0)));

        assertEquals(new BigDecimal("50.00"), actualPrice);
    }

    @Test
    void shouldReturnZeroForAnEmptyBasket() {
        BigDecimal actualPrice = pricingService.calculate(List.of());

        assertEquals(new BigDecimal("0.00"), actualPrice);
    }

    @Test
    void shouldRejectInvalidBasket() {
        List<BasketItem> basket = List.of(new BasketItem("Unknown Book", 1));

        assertThrows(InvalidBasketException.class,
                () -> pricingService.calculate(basket));
    }

    private static PricingService serviceWithLimits() {
        BookCatalogue catalogue = new BookCatalogue(
                Set.of("Clean Code", "Clean Architecture"));
        BasketValidator validator = new BasketValidator(
                catalogue,
                20,
                100);
        return new PricingService(
                validator,
                PricingFixtures.calculator());
    }
}
