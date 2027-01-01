package com.bnppf.books.validation;

import com.bnppf.books.pricing.BasketItem;
import com.bnppf.books.pricing.BookCatalogue;
import com.bnppf.books.pricing.InvalidBasketException;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BasketValidatorTest {

    private final BasketValidator basketValidator =
            validatorWithLimits(100);

    @Test
    void shouldAcceptValidBookTitles() {
        assertDoesNotThrow(() -> basketValidator.validate(List.of(
                new BasketItem("Clean Code", 1),
                new BasketItem("Clean Architecture", 1))));
    }

    @Test
    void shouldAcceptAnEmptyBasket() {
        assertDoesNotThrow(() -> basketValidator.validate(List.of()));
    }

    @Test
    void shouldRejectNullBasket() {
        assertRejected(
                basketValidator,
                "Basket cannot be null",
                null);
    }

    @Test
    void shouldRejectNullBasketItems() {
        assertRejected(
                basketValidator,
                "Basket cannot contain null items",
                Collections.singletonList(null));
    }

    @Test
    void shouldRejectUnknownBookTitles() {
        assertRejected(
                basketValidator,
                "Unknown book title: Unknown Book",
                List.of(new BasketItem("Unknown Book", 1)));
    }

    @Test
    void shouldRejectNegativeBookQuantities() {
        assertRejected(
                basketValidator,
                "Book quantity must be zero or greater: Clean Code",
                List.of(new BasketItem("Clean Code", -1)));
    }

    @Test
    void shouldRejectTitleWithDifferentCasing() {
        assertRejected(
                basketValidator,
                "Unknown book title: clean code",
                List.of(
                        new BasketItem("Clean Code", 1),
                        new BasketItem("clean code", 1)));
    }

    @Test
    void shouldRejectDuplicateTitles() {
        assertRejected(
                basketValidator,
                "Duplicate book title: Clean Code",
                List.of(
                        new BasketItem("Clean Code", 1),
                        new BasketItem("Clean Code", 1)));
    }

    @Test
    void shouldAcceptExactlyTheMaximumCopiesOfOneTitle() {
        assertDoesNotThrow(() -> basketValidator.validate(List.of(
                new BasketItem("Clean Code", 20))));
    }

    @Test
    void shouldRejectOneCopyOverTheTitleLimit() {
        assertRejected(
                basketValidator,
                "Maximum copies per title exceeded: Clean Code",
                List.of(new BasketItem("Clean Code", 21)));
    }

    @Test
    void shouldAcceptExactlyTheMaximumTotalCopies() {
        BasketValidator validator = validatorWithLimits(3);

        assertDoesNotThrow(() -> validator.validate(List.of(
                new BasketItem("Clean Code", 2),
                new BasketItem("Clean Architecture", 1))));
    }

    @Test
    void shouldRejectOneCopyOverTheTotalLimit() {
        BasketValidator validator = validatorWithLimits(3);

        assertRejected(
                validator,
                "Maximum total basket quantity exceeded",
                List.of(
                        new BasketItem("Clean Code", 2),
                        new BasketItem("Clean Architecture", 2)));
    }

    private static BasketValidator validatorWithLimits(
            int maxTotal) {

        return new BasketValidator(
                new BookCatalogue(Set.of(
                        "Clean Code",
                        "Clean Architecture")),
                20,
                maxTotal);
    }

    private static void assertRejected(
            BasketValidator validator,
            String expectedMessage,
            List<BasketItem> basket) {

        InvalidBasketException exception = assertThrows(
                InvalidBasketException.class,
                () -> validator.validate(basket));

        assertEquals(expectedMessage, exception.getMessage());
    }
}