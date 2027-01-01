package com.bnppf.books.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PricingCalculator {

    private static final int MONEY_SCALE = 2;

    private final BigDecimal unitPrice;
    private final DiscountPolicy discountPolicy;

    public PricingCalculator(BigDecimal unitPrice, DiscountPolicy discountPolicy) {
        this.unitPrice = unitPrice;
        this.discountPolicy = discountPolicy;
    }

    public BigDecimal calculate(List<Integer> quantities) {
        Map<List<Integer>, BigDecimal> priceCache = new HashMap<>();
        return calculateCheapestPrice(quantities, priceCache);
    }

    /**
     * Finds the minimum total price by exploring different book set combinations.
     * Caches calculated prices to avoid repeating work for the same remaining quantities.
     */
    private BigDecimal calculateCheapestPrice(
            List<Integer> quantities,
            Map<List<Integer>, BigDecimal> priceCache) {

        List<Integer> remainingQuantities = quantities.stream()
                .filter(quantity -> quantity > 0)
                .sorted(Comparator.reverseOrder())
                .toList();

        if (remainingQuantities.isEmpty()) {
            return BigDecimal.ZERO.setScale(MONEY_SCALE, RoundingMode.HALF_UP);
        }

        BigDecimal cachedTotalPrice = priceCache.get(remainingQuantities);

        if (cachedTotalPrice != null) {
            return cachedTotalPrice;
        }

        BigDecimal lowestTotalPrice = null;
        int maximumSetSize = Math.min(
                remainingQuantities.size(),
                discountPolicy.maximumSetSize());

        for (int setSize = 1; setSize <= maximumSetSize; setSize++) {
            BigDecimal currentTotalPrice = calculateSetPrice(setSize).add(
                    calculateCheapestPrice(
                            removeOneSet(remainingQuantities, setSize), priceCache));

            lowestTotalPrice = lowestTotalPrice == null
                    ? currentTotalPrice
                    : lowestTotalPrice.min(currentTotalPrice);
        }

        priceCache.put(remainingQuantities, lowestTotalPrice);

        return lowestTotalPrice;
    }

    // A set takes one copy from each of the titles with the most copies left
    private List<Integer> removeOneSet(List<Integer> sortedQuantities, int setSize) {
        List<Integer> quantitiesLeft = new ArrayList<>(sortedQuantities);
        for (int title = 0; title < setSize; title++) {
            quantitiesLeft.set(title, quantitiesLeft.get(title) - 1);
        }
        return quantitiesLeft;
    }

    private BigDecimal calculateSetPrice(int numberOfDifferentBooks) {
        BigDecimal discount = discountPolicy.discountFor(numberOfDifferentBooks);

        return unitPrice
                .multiply(BigDecimal.valueOf(numberOfDifferentBooks))
                .multiply(BigDecimal.ONE.subtract(discount))
                .setScale(MONEY_SCALE, RoundingMode.HALF_UP);
    }
}
