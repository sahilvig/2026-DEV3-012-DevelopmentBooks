# Development Books Pricing Application

## Overview

A Spring Boot REST API that calculates the price of a basket of books using configurable discount rules.
The application finds the cheapest valid combination of book sets rather than simply applying discounts greedily.

## Pricing rules

One copy of a book costs 50.00 EUR. Buying different titles together gives a discount on that set.

| Different books in a set | Discount |
|--------------------------|----------|
| 1                        | 0%       |
| 2                        | 5%       |
| 3                        | 10%      |
| 4                        | 20%      |
| 5                        | 25%      |

The available titles are:

- Clean Code
- The Clean Coder
- Clean Architecture
- Test Driven Development by Example
- Working Effectively With Legacy Code

The biggest set is not always the cheapest choice. For 2, 2, 2, 1 and 1 copies of the five books:

- a set of 5 plus a set of 3 costs 322.50 EUR
- two sets of 4 cost **320.00 EUR**, which is the price the API returns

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
* Maven does not need to be installed. The included Maven wrapper downloads it on first use.
*  Clone repository :
```bash
git clone https://github.com/sahilvig/2026-DEV3-012-DevelopmentBooks.git
cd 2026-DEV3-012-DevelopmentBooks
 
./mvnw clean test        # run all tests
./mvnw spring-boot:run   # start the application on port 8080
```
On Windows, use `mvnw.cmd` instead of `./mvnw`.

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

A greedy approach (always build the biggest set first) gives the wrong result for some baskets, as in the example above. Instead, `PricingCalculator`:

1. tries every possible size for the next set, taking the titles with the most copies left
2. calculates the cheapest price of the remaining books in the same way
3. keeps the lowest total, and remembers the result so the same remaining basket is not calculated twice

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