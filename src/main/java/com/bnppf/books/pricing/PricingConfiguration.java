package com.bnppf.books.pricing;

import com.bnppf.books.service.PricingService;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
@EnableConfigurationProperties(PricingProperties.class)
public class PricingConfiguration {

    @Bean
    public DiscountPolicy discountPolicy(PricingProperties properties) {
        return new DiscountPolicy(properties.getDiscounts());
    }

    @Bean
    public PricingCalculator pricingCalculator(
            PricingProperties properties,
            DiscountPolicy discountPolicy) {

        return new PricingCalculator(properties.getUnitPrice(), discountPolicy);
    }

    @Bean
    public PricingService pricingService(
            PricingProperties properties,
            PricingCalculator pricingCalculator) {

        return new PricingService(
                Set.copyOf(properties.getCatalogue()),
                pricingCalculator,
                properties.getLimits().getMaxCopiesPerTitle(),
                properties.getLimits().getMaxTotalCopies());
    }
}