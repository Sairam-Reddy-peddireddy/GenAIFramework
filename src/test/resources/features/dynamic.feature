Feature: AI Driven Login
  Scenario: Login to SwagLabs
    Given I am on the login page
    When I enter "standard_user" into "username_field"
    And I enter "secret_sauce" into "password_field"
    And I click "login_button"
    Then I log this run to AI