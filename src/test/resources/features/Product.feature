Feature: Fake Store Product API

  Background:
    Given the Fake Store API is available

  @smokeTest
  @createProduct
  Scenario: Create new product
    Given I have a product with title "Little Prince" and price 20.99
    And the product has description "A great product for everyone"
    And the product has category "Mistery"
    And the product has image "https://example.com/product-image.jpg"
    When I create the product via the Fake Store API
    Then the response code should be 201
    And the response should contain the product title "Little Prince"

  @smokeTest
  @getProducts
  Scenario: Get all products
    When I get all products via the API
    Then the response code should be 200
    And the response should return the list of products

  @regressionTest
  @getProductById
  Scenario: Get product by ID
    When I request product with ID 1 via the API
    Then the response code should be 200
    And the response should contain the product with ID 1

  @smokeTest
  @updateProductById
  Scenario: Update product price
    When I update the price of the product with ID 1 to 25.98 via the API
    Then the response code should be 200
    And the response should contain the updated price 25.98 for product with ID 1

  @smokeTest
  @deleteProductById
  Scenario: Delete product by ID
    When I delete the product with ID 11 via the API
    Then the response code should be 200
    And the response code should confirm deletion of product with ID 11

