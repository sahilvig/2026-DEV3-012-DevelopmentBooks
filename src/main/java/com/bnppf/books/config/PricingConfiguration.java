package com.bnppf.books.config;

import com.bnppf.books.pricing.BookCatalogue;
import com.bnppf.books.pricing.DiscountPolicy;
import com.bnppf.books.pricing.PricingCalculator;
import com.bnppf.books.service.PricingService;
import com.bnppf.books.validation.BasketValidator;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
@EnableConfigurationProperties(PricingProperties.class)
public class PricingConfiguration {

    @Bean
    public BookCatalogue bookCatalogue(PricingProperties properties) {
        return new BookCatalogue(Set.copyOf(properties.getCatalogue()));
    }

    @Bean
    public BasketValidator basketValidator(PricingProperties properties,
                                           BookCatalogue bookCatalogue) {

        return new BasketValidator(
                bookCatalogue,
                properties.getLimits().getMaxCopiesPerTitle(),
                properties.getLimits().getMaxTotalCopies());
    }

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
            BasketValidator basketValidator,
            PricingCalculator pricingCalculator) {
        return new PricingService(
                basketValidator,
                pricingCalculator);
    }
}
