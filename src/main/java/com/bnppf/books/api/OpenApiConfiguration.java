package com.bnppf.books.api;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "Development Books Pricing API",
                version = "1.0",
                description = "Calculates book basket prices using configurable discounts.",
                contact = @Contact(
                        name = "Development Books Pricing Application"
                )
        )
)
public class OpenApiConfiguration {
}