Feature: Login functionality on SauceDemo

  Background:
    Given User is on SauceDemo login page

  @Positive
  Scenario: Successful login with valid credentials
    When User enters username "standard_user" and password "secret_sauce"
    And User clicks login button
    Then Inventory page should be displayed

  @Negative
  Scenario: Login fails with invalid credentials
    When User enters username "wrong_user" and password "wrong_pass"
    And User clicks login button
    Then Error message "Epic sadface: Username and password do not match any user in this service" should be shown

  @Negative
  Scenario: Login fails with empty username
    When User enters username "" and password "secret_sauce"
    And User clicks login button
    Then Error message "Epic sadface: Username is required" should be shown

  @Negative
  Scenario: Login fails with empty password
    When User enters username "standard_user" and password ""
    And User clicks login button
    Then Error message "Epic sadface: Password is required" should be shown

    # Using Scenario Outline to cover multiple negative cases
  @Negative
  Scenario Outline: Login fails with empty password
    When User enters username "<username>" and password "<password>"
    And User clicks login button
    Then Error message "<errorMessage>" should be shown
  Examples:
      | username      | password   | errorMessage                                                              |
      | wrong_user    | wrong_pass | Epic sadface: Username and password do not match any user in this service |
      |               |            | Epic sadface: Username is required                                        |
      | standard_user |            | Epic sadface: Password is required                                        |

