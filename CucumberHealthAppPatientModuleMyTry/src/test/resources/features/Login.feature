
Feature: Login to HealthApp

  Scenario Outline: Successful login and validate title and URL
    Given I am on the login page
    When I enter username <username> and password <password>
    And I click on the Login button
    And I validate title of home page
	And I validate URL of home page 
	Then successfully login and validated homepage

	  Examples:
    | username | password |
    | admin    | pass123  | 
