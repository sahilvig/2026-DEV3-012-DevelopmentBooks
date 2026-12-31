package com.bnppf.books.pricing;

import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.assertj.core.api.Assertions.assertThat;

class PricingPropertiesTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(PropertiesOnly.class)
            .withPropertyValues(
                    "pricing.discounts.2=0.05",
                    "pricing.catalogue=Clean Code",
                    "pricing.limits.max-copies-per-title=20",
                    "pricing.limits.max-total-copies=100");

    @Test
    void shouldStartWithValidPricingRules() {
        contextRunner.withPropertyValues("pricing.unit-price=50.00")
                .run(context -> assertThat(context).hasNotFailed());
    }

    @Test
    void shouldFailStartupWhenUnitPriceIsMissing() {
        contextRunner.run(context -> assertThat(context).hasFailed());
    }

    @Test
    void shouldFailStartupWhenDiscountExceedsOneHundredPercent() {
        contextRunner.withPropertyValues("pricing.unit-price=50.00", "pricing.discounts.2=1.50")
                .run(context -> assertThat(context).hasFailed());
    }

    @EnableConfigurationProperties(PricingProperties.class)
    static class PropertiesOnly {
    }
}
