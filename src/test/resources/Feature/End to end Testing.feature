Feature: Ecommerce end to end testing

Scenario: Complete purchase flow

Given User opens the ecommerce website
When User signs up with valid details
And User login with username and password
And User view the product
And User add the product to the cart
And User proceed to checkout
And User enter the payment details and confirmed order
Then  User logout 
