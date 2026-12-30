package com.bnppf.books.service;

import com.bnppf.books.pricing.BookCatalogue;
import com.bnppf.books.pricing.PricingCalculator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

public class PricingService {

    private final BookCatalogue bookCatalogue;
    private final PricingCalculator pricingCalculator;

    public PricingService(Set<String> catalogue, PricingCalculator pricingCalculator) {
        this.bookCatalogue = new BookCatalogue(catalogue);
        this.pricingCalculator = pricingCalculator;
    }

    public BigDecimal calculate(Map<String, Integer> basket) {
        validateBasket(basket);

        var quantities = new ArrayList<Integer>();

        for (Integer quantity : basket.values()) {
            quantities.add(quantity);
        }

        return pricingCalculator.calculate(quantities);
    }

    private void validateBasket(Map<String, Integer> basket) {
        if (basket == null) {
            throw new IllegalArgumentException("Basket cannot be null");
        }

        for (Map.Entry<String, Integer> item : basket.entrySet()) {
            bookCatalogue.validateTitle(item.getKey());
            validateQuantity(item.getKey(), item.getValue());
        }
    }

    private void validateQuantity(String title, Integer quantity) {
        if (quantity == null || quantity < 0) {
            throw new IllegalArgumentException(
                    "Book quantity must be zero or greater: " + title);
        }
    }
}