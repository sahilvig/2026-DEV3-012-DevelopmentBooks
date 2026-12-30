package com.bnppf.books.pricing;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

public class PricingService {

    private final Set<String> catalogue;
    private final PricingCalculator pricingCalculator;

    public PricingService(Set<String> catalogue, PricingCalculator pricingCalculator) {
        this.catalogue = Set.copyOf(catalogue);
        this.pricingCalculator = pricingCalculator;
    }

    public BigDecimal calculate(Map<String, Integer> basket) {
        validateBasket(basket);

        var quantities = new ArrayList<Integer>();

        for (Map.Entry<String, Integer> item : basket.entrySet()) {
            quantities.add(item.getValue());
        }

        return pricingCalculator.calculate(quantities);
    }

    private void validateBasket(Map<String, Integer> basket) {
        if (basket == null) {
            throw new IllegalArgumentException("Basket cannot be null");
        }

        for (Map.Entry<String, Integer> item : basket.entrySet()) {
            String title = item.getKey();
            Integer quantity = item.getValue();

            if (!catalogue.contains(title)) {
                throw new IllegalArgumentException("Unknown book title: " + title);
            }

            if (quantity == null || quantity < 0) {
                throw new IllegalArgumentException(
                        "Book quantity must be zero or greater: " + title);
            }
        }
    }
}