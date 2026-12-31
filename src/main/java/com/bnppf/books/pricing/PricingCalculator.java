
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

        for (int numberOfDifferentBooks = 1;
             numberOfDifferentBooks <= maximumSetSize;
             numberOfDifferentBooks++) {

            List<Integer> remainingQuantitiesAfterSet =
                    new ArrayList<>(remainingQuantities);

            for (int i = 0; i < numberOfDifferentBooks; i++) {
                remainingQuantitiesAfterSet.set(
                        i,
                        remainingQuantitiesAfterSet.get(i) - 1);
            }

            BigDecimal currentSetPrice = calculateSetPrice(numberOfDifferentBooks);

            BigDecimal currentTotalPrice = currentSetPrice.add(
                    calculateCheapestPrice(remainingQuantitiesAfterSet, priceCache));

            if (lowestTotalPrice == null
                    || currentTotalPrice.compareTo(lowestTotalPrice) < 0) {
                lowestTotalPrice = currentTotalPrice;
            }
        }

        priceCache.put(remainingQuantities, lowestTotalPrice);

        return lowestTotalPrice;
    }

    private BigDecimal calculateSetPrice(int numberOfDifferentBooks) {
        BigDecimal discount = discountPolicy.discountFor(numberOfDifferentBooks);

        return unitPrice
                .multiply(BigDecimal.valueOf(numberOfDifferentBooks))
                .multiply(BigDecimal.ONE.subtract(discount))
                .setScale(MONEY_SCALE, RoundingMode.HALF_UP);
    }
}
