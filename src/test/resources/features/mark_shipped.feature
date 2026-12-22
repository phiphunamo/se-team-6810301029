Feature: See orders and mark shipped
  As the shop owner
  So that no order is lost between chats
  I want to see all paid orders in one list and mark each as shipped

  Background:
    Given order 1024 of 398 baht is paid
    And order 1025 of 150 baht is waiting for payment

  Scenario: Happy path - a shipped order leaves the To ship list
    Given the To ship list shows only order 1024
    When the owner marks order 1024 as shipped
    Then order 1024 is "SHIPPED"
    And the To ship list is empty

  Scenario: Sad path - an unpaid order cannot be shipped
    When the owner marks order 1025 as shipped
    Then I see the message "Only a paid order can be shipped"
    And order 1025 is "UNPAID"
    And the To ship list shows only order 1024
