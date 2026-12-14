# Orion Catalog

A product catalog API for a small Philippine specialty grocer. Search, category filters, and pagination sit in Spring Data so a React storefront can stay thin.

I built this to keep the Java side of my stack sharp: JPA mappings, a real search query, OpenAPI, and tests that hit the HTTP layer.

## Stack

- Java 21, Spring Boot 3.4, Spring Data JPA, H2
- springdoc OpenAPI at `/docs`
- Runs on port 8081 so it can sit next to Nara Desk

## Run

```
mvn spring-boot:run
```

Swagger UI: `http://localhost:8081/docs`

## Try it

```
curl "http://localhost:8081/api/categories"
curl "http://localhost:8081/api/products?q=coffee&page=0&size=5"
curl "http://localhost:8081/api/products?category=pantry"
curl "http://localhost:8081/api/products/ORB-001"
```

## Tests

```
mvn test
```

Seed catalog covers coffee, pantry, and home goods with Philippine SKUs and peso prices.
