Feature: Add to cart
  As a customer
  So that I can buy several products in one order
  I want to add products and quantities to a cart

  Background:
    Given the shop sells "T-shirt" for 199 baht with 3 left
    And the shop sells "Cap" for 150 baht with 5 left

  Scenario: Happy path - the cart shows each product and the total
    When I add 2 "T-shirt" to the cart
    And I add 1 "Cap" to the cart
    Then the cart has 2 "T-shirt"
    And the cart has 1 "Cap"
    And the cart total is 548 baht

  Scenario: Sad path - more than the stock is refused
    Given I add 2 "T-shirt" to the cart
    When I add 2 "T-shirt" to the cart
    Then I see the message "Only 3 left"
    And the cart has 2 "T-shirt"
    And the cart total is 398 baht
