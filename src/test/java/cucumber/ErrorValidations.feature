@tag
Feature: Error validation
       I want to use this template for my feature file
       

  @ErrorValidation
  Scenario Outline: Positive Test of Submmitting the order
     Given I landed on Ecommerce Page
    When   Logged in with username <name> and password <password>
    Then "Incorrect email  password." message is displayed 


    Examples:
      | name                      | password |
      | manisai17012002@gmail.com | Manisai@ | 
