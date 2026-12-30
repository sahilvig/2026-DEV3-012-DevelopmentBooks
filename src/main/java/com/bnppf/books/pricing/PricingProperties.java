package com.bnppf.books.pricing;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Validated
@ConfigurationProperties(prefix = "pricing")
public class PricingProperties {

    @DecimalMin("0.01")
    private BigDecimal unitPrice;

    @NotEmpty
    private Map<Integer, BigDecimal> discounts;

    @NotEmpty
    private List<String> catalogue;

    @Valid
    private Limits limits = new Limits();

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Map<Integer, BigDecimal> getDiscounts() {
        return discounts;
    }

    public void setDiscounts(Map<Integer, BigDecimal> discounts) {
        this.discounts = discounts;
    }

    public List<String> getCatalogue() {
        return catalogue;
    }

    public void setCatalogue(List<String> catalogue) {
        this.catalogue = catalogue;
    }

    public Limits getLimits() {
        return limits;
    }

    public void setLimits(Limits limits) {
        this.limits = limits;
    }

    public static class Limits {

        @Min(1)
        private int maxCopiesPerTitle;

        @Min(1)
        private int maxTotalCopies;

        public int getMaxCopiesPerTitle() {
            return maxCopiesPerTitle;
        }

        public void setMaxCopiesPerTitle(int maxCopiesPerTitle) {
            this.maxCopiesPerTitle = maxCopiesPerTitle;
        }

        public int getMaxTotalCopies() {
            return maxTotalCopies;
        }

        public void setMaxTotalCopies(int maxTotalCopies) {
            this.maxTotalCopies = maxTotalCopies;
        }
    }
}