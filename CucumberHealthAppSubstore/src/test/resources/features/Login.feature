Feature: Verify user login and SubStore module

  Scenario Outline: Successful login and validate SubStore element
    Given I am on the login page
    When I enter username <username>
    And I enter password <password>
    And I click on the Login button
    And I scroll down to the SubStore menu
    And I click on the SubStore module
    Then I should see that the SubStore module is present

  Examples:
    | username | password |
    | admin    | pass123  |
