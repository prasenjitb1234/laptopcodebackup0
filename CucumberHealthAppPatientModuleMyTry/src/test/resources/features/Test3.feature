Feature: Search Patient Textbox Placeholder

  Background:
    Given I am logged in with username "admin" and password "pass123"
    And I am on the Search Patient page

  Scenario: Verify placeholder text of Search Patient textbox
    When I get the placeholder text of the search textbox
    Then the placeholder text should be "Search (Minimum 3 Character)"
