
package com.bnppf.books.validation;

import com.bnppf.books.pricing.BasketItem;
import com.bnppf.books.pricing.BookCatalogue;
import com.bnppf.books.pricing.InvalidBasketException;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class BasketValidator {

    private final BookCatalogue bookCatalogue;
    private final int maxCopiesPerTitle;
    private final int maxTotalCopies;

    public BasketValidator(
            BookCatalogue bookCatalogue,
            int maxCopiesPerTitle,
            int maxTotalCopies) {
        this.bookCatalogue = bookCatalogue;
        this.maxCopiesPerTitle = maxCopiesPerTitle;
        this.maxTotalCopies = maxTotalCopies;
    }

    public void validate(List<BasketItem> basket) {
        if (basket == null) {
            throw new InvalidBasketException("Basket cannot be null");
        }
        Set<String> seenTitles =
                new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        long totalCopies = 0;
        for (BasketItem item : basket) {
            validateItem(item);
            if (!seenTitles.add(item.title())) {
                throw new InvalidBasketException(
                        "Duplicate book title: " + item.title());
            }
            totalCopies += item.quantity();
            if (totalCopies > maxTotalCopies) {
                throw new InvalidBasketException(
                        "Maximum total basket quantity exceeded");
            }
        }
    }

    private void validateItem(BasketItem item) {
        if (item == null) {
            throw new InvalidBasketException(
                    "Basket cannot contain null items");
        }
        bookCatalogue.validateTitle(item.title());
        if (item.quantity() < 0) {
            throw new InvalidBasketException(
                    "Book quantity must be zero or greater: " + item.title());
        }
        if (item.quantity() > maxCopiesPerTitle) {
            throw new InvalidBasketException(
                    "Maximum copies per title exceeded: " + item.title());
        }
    }
}
