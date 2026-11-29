
Feature: Shopping Cart Functionality

  @smoke @regression
  Scenario: B01 - Verify product quantity in cart

    Given the user is on the Automation Exercise website
    When the user searches for "Blue Top"
    And the user opens the product details of "Blue Top"
    And the user sets the product quantity to 2
    And the user adds the product to the cart
    Then the cart should contain "Blue Top"
    And the quantity of "Blue Top" should be 2



  @regression
  Scenario: B02 - Remove product from cart

    Given the user is on the Automation Exercise website
    When the user searches for "Blue Top"
    And the user opens the product details of "Blue Top"
    And the user adds the product to the cart
    Then the cart should contain "Blue Top"
    When the user removes "Blue Top" from the cart
    Then "Blue Top" should not be present in the cart
    And the shopping cart should be empty
    
    
   @regression @B03
  Scenario: B03 - Verify guest checkout

    Given the user is on the Automation Exercise website
    When the user searches for "Blue Top"
    And the user opens the product details of "Blue Top"
    And the user adds the product to the cart
    Then the cart should contain "Blue Top"
    When the user proceeds to checkout
    Then the Register Login popup should be displayed
    
    
  @regression @B04
  Scenario: B04 - Complete checkout and payment

    Given the user is on the Automation Exercise website
    When the user searches for "Blue Top"
    And the user opens the product details of "Blue Top"
    And the user adds the product to the cart
    Then the cart should contain "Blue Top"
    When the user proceeds to checkout
    And the user clicks Register Login
    And the user registers a new account
    Then the account should be created successfully
    When the user continues to the shopping cart
    And the user proceeds to checkout
    Then the delivery and billing addresses should be displayed
    And the order review should contain "Blue Top"
    When the user places the order
    And the user enters dummy payment details
    And the user confirms the payment
    Then the order should be placed successfully


