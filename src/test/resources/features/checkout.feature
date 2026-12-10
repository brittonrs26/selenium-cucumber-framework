Feature: Checkout Flow

  Background:
    Given the user is on the login page
    And the user logs in with username "standard_user" and password "secret_sauce"

  @smoke @positive @checkout
  Scenario: Complete end-to-end checkout with live price consistency and audit log
    When the user adds the following items to the cart:

      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |

    And the user navigates to the cart
    Then the cart should match the catalog items and prices
    When the user proceeds to checkout
    And the user enters checkout information with first name "Jane", last name "Doe", and postal code "06111" value
    Then the overview page should match the catalog prices, tax, and grand total
    When the user finishes the checkout
    Then the order confirmation message "Thank you for your order!" should be displayed
    When the user clicks Back Home button
    Then the user is returned to "Products" Page