# Development Books Pricing Application

## Overview

A Spring Boot REST API that calculates the price of a basket of books using configurable discount rules.

The application finds the cheapest valid combination of book sets rather than simply applying discounts greedily.

## Technology Stack

* Java
* Spring Boot
* Spring Web
* Spring Validation
* Maven
* JUnit 5
* Mockito
* MockMvc
* Springdoc OpenAPI

## Requirements

* Java 25
* Maven

## Run the application

* Install Java 25
* Install Maven
*  Clone repository from https://github.com/sahilvig/2026-DEV3-012-DevelopmentBooks
* To compile application, run "mvn clean -U install"
* To launch application (on port 8080 by default), run "mvn spring-boot:run"
```bash
mvn spring-boot:run
```

The application starts on port 8080 by default.

## Run tests

```bash
mvn clean test
```

## Configuration

Pricing rules are defined in `src/main/resources/application.yml`.

```yaml
pricing:
  unit-price: 50.00

  discounts:
    2: 0.05
    3: 0.10
    4: 0.20
    5: 0.25

  catalogue:
    - Clean Code
    - The Clean Coder
    - Clean Architecture
    - Test Driven Development by Example
    - Working Effectively With Legacy Code

  limits:
    max-copies-per-title: 20
    max-total-copies: 100
```

The application validates its configuration when it starts.

## REST API

When using Postman:

1. Select POST.
2. Open the Body tab.
3. Select raw.
4. Choose JSON from the format dropdown.
5. Postman automatically sets the Content-Type header.

Requests without the required Content-Type header may return HTTP 415 Unsupported Media Type.

### Example using cURL

```bash
curl -X POST http://localhost:8080/api/v1/pricing \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "items": [
      {
        "title": "Clean Code",
        "quantity": 2
      },
      {
        "title": "Clean Architecture",
        "quantity": 1
      }
    ]
  }'
```

### Calculate basket price

POST `/api/v1/pricing`

Example request:

```json
{
  "items": [
    {
      "title": "Clean Code",
      "quantity": 2
    },
    {
      "title": "Clean Architecture",
      "quantity": 1
    }
  ]
}
```

Example response:

```json
{
  "totalPrice": 145.00,
  "currency": "EUR"
}
```
### HTTP Headers

The pricing endpoint expects a JSON request body.

Required header:

```http
Content-Type: application/json
```

Optional response preference:

```http
Accept: application/json
```

Expected HTTP status: 200 OK.
### Validation

The API rejects:

* Unknown book titles.
* Negative quantities.
* Fractional quantities.
* Duplicate titles.
* Empty baskets.
* Quantities exceeding configured limits.

Invalid requests return HTTP 400.

## API Documentation

Start the application and open:

`http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON:

`http://localhost:8080/v3/api-docs`

## Architecture

The application separates responsibilities:

* `PricingController` handles HTTP requests.
* `PricingRequest` and `PricingResponse` define the API contract.
* `PricingService` validates the basket and prepares quantities.
* `BookCatalogue` validates available book titles.
* `PricingCalculator` calculates the cheapest price.
* `DiscountPolicy` provides configurable discount rules.
* `PricingProperties` loads and validates application configuration.

## Pricing Algorithm

The calculator explores different possible book set sizes and recursively calculates the remaining basket price.

It selects the combination with the lowest total price.

Memoization caches previously calculated states to avoid repeating calculations.

## Testing Approach

The project follows Test Driven Development.

The development process uses Red, Green and Refactor cycles.

Tests cover empty baskets, individual books, discount tiers, repeated quantities, optimal grouping, validation and REST API behaviour.

## Design Principles

* Single Responsibility Principle.
* Separation of concerns.
* Dependency injection.
* Immutable pricing rules.
* BigDecimal for monetary calculations.
* KISS and clean code.