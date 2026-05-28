Feature: OrangeHRM User Authentication and Administration Portal
  As an HR Administrator
  I want to securely access the platform and manage system users
  So that corporate personnel data remains consistent and restricted

  Background:
    Given the user navigates to the OrangeHRM login page

  @Smoke @Regression @Positive
  Scenario: Verify successful login with authorized admin credentials
    When the user submits valid administrative credentials
    Then they should be redirected to the main dashboard
    And the dashboard header should be displayed clearly

  @Dashboard @Smoke
  Scenario: Verify dashboard default interface state
    Given the user is logged into the dashboard as an admin
    When the user verifies the presence of the dashboard title
    Then the dashboard page elements should load properly

  @Regression @Nagetive
  Scenario Outline: Verify login failure with invalid credentials
    When the user attempts to sign in with username "<username>" and password "<password>"
    Then an error message displaying "<error_message>" should appear
    And the user remains on the login interface

    Examples:
      | username | password  | error_message       |
      | Invalid  | admin123  | Invalid credentials |
      | Admin    | wrongPass | Invalid credentials |
      |          |           | Required            |