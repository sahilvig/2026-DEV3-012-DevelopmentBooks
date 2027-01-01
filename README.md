# Development Books Pricing Application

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

## Requirements

- JDK 25

Maven does not need to be installed. The included Maven wrapper downloads it on first use.

## Build, test and run

```bash
git clone https://github.com/sahilvig/2026-DEV3-012-DevelopmentBooks.git
cd 2026-DEV3-012-DevelopmentBooks

./mvnw clean test        # run all tests
./mvnw spring-boot:run   # start the application on port 8080
```

On Windows, use `mvnw.cmd` instead of `./mvnw`.

## Using the API

`POST /api/v1/pricing` with a JSON body:

```bash
curl -X POST http://localhost:8080/api/v1/pricing \
  -H "Content-Type: application/json" \
  -d '{
    "items": [
      { "title": "Clean Code", "quantity": 2 },
      { "title": "Clean Architecture", "quantity": 1 }
    ]
  }'
```

Response:

```json
{
  "totalPrice": 145.00,
  "currency": "EUR"
}
```

With the application running, the API documentation is available at:

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## Validation

The API returns HTTP 400 when:

- the basket is empty or contains a null item
- a title is blank or does not match the catalogue exactly, including capitals
- the same title appears twice
- a quantity is missing, negative or not a whole number
- there are more than 20 copies of one title, or more than 100 copies in total

A quantity of 0 is accepted and adds nothing to the price.

A rejected basket returns a message, for example:

```json
{ "error": "Duplicate book title: Clean Code" }
```

A request that is not sent as `application/json` returns HTTP 415.

## Configuration

Books, prices, discounts and limits are set in `src/main/resources/application.yaml`, so they can be changed without touching the code.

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

To add a book, add its title to `catalogue`. To discount a larger set, add its size under `discounts`.

The application does not start if the unit price is missing or not positive, a discount is outside 0 to 1, the catalogue or discounts are empty, or a limit is below 1.

## Design

| Package   | Responsibility |
|-----------|----------------|
| `api`     | REST controller, request and response records, error handling, OpenAPI |
| `service` | Validates the basket, then asks for its price |
| `validation` | Basket rules: known titles, duplicates and quantity limits |
| `pricing` | Price calculation, discounts and catalogue, with no Spring dependencies |
| `config`  | Spring wiring and validated configuration properties |

Money is calculated with `BigDecimal` and rounded to two decimals.

### Finding the cheapest price

A greedy approach (always build the biggest set first) gives the wrong result for some baskets, as in the example above. Instead, `PricingCalculator`:

1. tries every possible size for the next set, taking the titles with the most copies left
2. calculates the cheapest price of the remaining books in the same way
3. keeps the lowest total, and remembers the result so the same remaining basket is not calculated twice

## Testing

The project was developed test-first. The tests cover:

- discount tiers and cheapest grouping
- basket rules, including the exact quantity limits
- the REST API and its error cases
- startup validation of the configuration
- the OpenAPI documentation

## Technology

Java 25, Spring Boot 4, Spring Web MVC, Jakarta Bean Validation, springdoc-openapi, Maven, JUnit 6 and MockMvc.

## Design Principles

* Single Responsibility Principle.
* Separation of concerns.
* Dependency injection.
* Immutable pricing rules.
* BigDecimal for monetary calculations.
* KISS and clean code.

## Future Enhancements

1. Introduce a Book Catalogue API to search, retrieve, add and update books using unique book IDs.
2. Extend the pricing engine with promotional codes, loyalty discounts and configurable pricing strategies.
3. Provide detailed pricing quotes with individual book prices, applied discounts and total savings.
4. Integrate a database to manage books, prices and discount rules dynamically.
5. Introduce monitoring, distributed tracing, performance testing and containerised deployment to support future scalability.