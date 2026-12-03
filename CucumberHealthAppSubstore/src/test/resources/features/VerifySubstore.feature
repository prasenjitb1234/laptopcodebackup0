Feature: Verify SubStore page

  Background:
    Given I am logged in as a valid user

  Scenario: Verify "Select your Substore" heading and sub-module tiles
    When I click on the SubStore module from the main navigation menu
    Then I should see the heading "Select your Substore"
    And I should see all the expected sub-module tiles displayed
