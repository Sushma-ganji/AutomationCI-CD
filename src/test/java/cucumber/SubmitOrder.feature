@tag
Feature: Purchase the order from Ecommerce WebSite
  As a registered user, I want to log into my account so I can access my dashboard.

  Background:
    Given I landed on Ecommerce Page

  @Regression
  Scenario Outline: Positive Test of Submitting Order
    Given Login in with username <username> and password <password>
    When I add product "<productName>" to Cart
    And Checkout <productName> and submit the order
    Then "Thankyou for the order." message should be displayed on confirmation Page

    Examples:
      | username                  | password     | productName |
      | sushmaganji1999@gmail.com | Sushma123!@# | ZARA COAT 3 |
