package com.bnppf.books.service;

import com.bnppf.books.pricing.BasketItem;
import com.bnppf.books.pricing.PricingCalculator;
import com.bnppf.books.validation.BasketValidator;

import java.math.BigDecimal;
import java.util.List;

public class PricingService {

    private final BasketValidator basketValidator;
    private final PricingCalculator pricingCalculator;

    public PricingService(
            BasketValidator basketValidator,
            PricingCalculator pricingCalculator) {

        this.basketValidator = basketValidator;
        this.pricingCalculator = pricingCalculator;
    }

    public BigDecimal calculate(List<BasketItem> basket) {
        basketValidator.validate(basket);

        List<Integer> quantities = basket.stream()
                .map(BasketItem::quantity)
                .toList();

        return pricingCalculator.calculate(quantities);
    }
}