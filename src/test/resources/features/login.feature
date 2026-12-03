Feature: User Authentication
  As a registered user
  I want to log into the application
  So that I can access the product catalog

  @smoke @positive
  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the user should be redirected to the inventory dashboard

  @regression @negative
  Scenario: Failed login with locked-out user credentials
    Given the user is on the login page
    When the user logs in with username "locked_out_user" and password "secret_sauce"
    Then an error message containing "Sorry, this user has been locked out" should be displayed
