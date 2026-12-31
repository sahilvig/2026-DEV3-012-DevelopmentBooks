package com.bnppf.books.service;

import com.bnppf.books.pricing.BookCatalogue;
import com.bnppf.books.pricing.PricingCalculator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PricingService {

    private final BookCatalogue bookCatalogue;
    private final PricingCalculator pricingCalculator;
    private final int maxCopiesPerTitle;
    private final int maxTotalCopies;

    public PricingService(
            Set<String> catalogue,
            PricingCalculator pricingCalculator,
            int maxCopiesPerTitle,
            int maxTotalCopies) {

        this.bookCatalogue = new BookCatalogue(catalogue);
        this.pricingCalculator = pricingCalculator;
        this.maxCopiesPerTitle = maxCopiesPerTitle;
        this.maxTotalCopies = maxTotalCopies;
    }

    public BigDecimal calculate(Map<String, Integer> basket) {
        validateBasket(basket);

        List<Integer> quantities = new ArrayList<>();

        for (Integer quantity : basket.values()) {
            quantities.add(quantity);
        }

        return pricingCalculator.calculate(quantities);
    }

    private void validateBasket(Map<String, Integer> basket) {
        if (basket == null) {
            throw new IllegalArgumentException("Basket cannot be null");
        }
        int totalCopies = 0;
        for (Map.Entry<String, Integer> item : basket.entrySet()) {
            bookCatalogue.validateTitle(item.getKey());
            validateQuantity(item.getKey(), item.getValue());
            if (item.getValue() > maxCopiesPerTitle) {
                throw new IllegalArgumentException(
                        "Maximum copies per title exceeded: " + item.getKey());
            }
            totalCopies += item.getValue();
        }
        if (totalCopies > maxTotalCopies) {
            throw new IllegalArgumentException(
                    "Maximum total basket quantity exceeded");
        }
    }

    private void validateQuantity(String title, Integer quantity) {
        if (quantity == null || quantity < 0) {
            throw new IllegalArgumentException(
                    "Book quantity must be zero or greater: " + title);
        }
    }
}