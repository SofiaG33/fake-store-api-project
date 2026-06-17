# Fake Store API Automation Framework

API test automation framework built with Java + Maven using Cucumber (TestNG runner), RestAssured, Lombok, Jackson, and SLF4J.

## Objective

Automate CRUD behavior for `https://fakestoreapi.com` using BDD:
- Create product (POST)
- Retrieve product (GET)
- Retrieve all products (GET all)
- Update product (PUT)
- Delete product (DELETE)
- Verify deletion

## Tools and Technologies

- Java 21
- Maven  
- TestNG
- Cucumber
- RestAssured
- Lombok
- Jackson Databind
- SLF4J + Logback

## Project Structure

fake-store-api-framework
├── pom.xml
├── testng.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── config/
│   │       │   └── BaseConfig.java
│   │       ├── dto/
│   │       │   ├── request/
│   │       │   │   └── ProductRequestDto.java
│   │       │   └── response/
│   │       │       └── ProductResponseDto.java
│   │       └── utils/
│   │           └── TestDataFactory.java
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java
│       │   ├── hooks
│       │   │      └──Hooks.java
│       │   ├── runner/
│       │   │   └── CucumberTestsRunner.java
│       │   ├── service/
│       │   │   └── ProductService.java
│       │   ├── steps/
│       │   │   └── ProductSteps.java
│       │   └── tests/
│       │       └── ProductTests.java
│       └── resources/
│           └── features/
│               └── Product.feature
└── target

## Prerequisites

- Java 21+ installed
- Maven installed (`brew install maven` on macOS)

##  Commands to Run Tests

### Run all tests

mvn clean test

### Run only smoke tests

mvn clean test -Dcucumber.filter.tags="@smokeTest"


### Run only regression tests

mvn clean test -Dcucumber.filter.tags="@regressionTest"


### Compile only

mvn clean compile


## Configuration

- Base URL: `https://fakestoreapi.com` (configured in `BaseConfig.java`)
- Default headers: `Accept: application/json`, `Content-Type: application/json`
- Logging: SLF4J with Logback configure for console output

## Design Notes

- **Thin step definitions**: Steps delegate to an API client or service layer (RestAssured calls)
- **DTO-based**: Request/response data modeled as POJOs with Lombok `@Builder`
- **Test data factory**: Creates unique test payloads for repeated, isolated runs
- **Shared setup**: Hooks handle `RequestSpecification` initialization and cleanup
- **Tags**: Use `@smokeTest` and `@regressionTest` to group and filter scenarios

## Test Flow (Example Scenario)

1. **Given** a unique product payload
2. **When** I create the product via the API
3. **Then** response status should be 201
4. **And** response contains the created product data
5. **When** I retrieve the created product
6. **Then** retrieved product matches request data
7. **When** I delete the product
8. **Then** delete response status is 200

## Reporting

After test execution, check:
- Cucumber HTML report: `target/cucumber-reports/cucumber.html`
- Cucumber JSON report: `target/cucumber-reports/cucumber.json`
- TestNG reports: `target/surefire-reports/`

## Known API Behavior

- FakeStore API routes:
  - `POST /products` -> returns 201 with created product
  - `GET /products` -> returns 200 with an array of products
  - `GET /products/{id}` -> returns 200 with product
  - `PUT /products/{id}` -> returns 200 with updated product
  - `DELETE /products/{id}` -> returns 200 but does not persist deletion
  - `GET /products/{id}` after deletion -> doesn't return 404
  The external fake API does not consistently persist delete operations, so deletion verification is limited to the DELETE response status.

## Author

Sofia Geoldes  
Date: June 2026

