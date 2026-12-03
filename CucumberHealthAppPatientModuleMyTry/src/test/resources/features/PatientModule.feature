Feature: Patient Module Sub-Modules Visibility

  Background:
    Given I am logged in with username "admin" and password "pass123"

  Scenario: Verify "Search Patient" and "Register Patient" sub-modules are visible
    When I expand the Patient Module
    Then the sub-module "Search Patient" should be visible
    And the sub-module "Register Patient" should be visible
