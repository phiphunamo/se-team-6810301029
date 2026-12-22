# OPEN, ask the customer proxy (docs/ai/backlog-review.md):
# 1. How long may a customer take to pay? The draft guessed 15 minutes, so no time is tested here.
# 2. When does the stock go down? The draft guessed after payment, so stock is not tested here.
Feature: Pay with PromptPay QR
  As a customer
  So that I can pay without sending a slip by chat
  I want to pay for my cart by scanning a PromptPay QR code

  Background:
    Given order 1024 of 398 baht is waiting for payment

  Scenario: Happy path - the payment is confirmed
    When PromptPay confirms 398 baht for order 1024
    Then order 1024 is "PAID"

  Scenario: Sad path - the payment is not confirmed, then the customer tries again
    When PromptPay does not confirm the payment for order 1024
    Then order 1024 is "UNPAID"
    When PromptPay confirms 398 baht for order 1024
    Then order 1024 is "PAID"
