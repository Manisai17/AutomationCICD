@tag
Feature: Purchase the order from Ecommerce Website
       I want to use this template for my feature file

  Background:
    Given I landed on Ecommerce Page

  @Regression
  Scenario Outline: 
    Given Logged in with username <name> and password <password>
    When I add product "<productName>" to Cart
   And Checkout "<productName>" and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

    Examples:
      | name                      | password   | productName |
      | manisai17012002@gmail.com | Manisai@17 | ZARA COAT 3 |
