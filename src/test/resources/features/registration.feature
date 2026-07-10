@registration
Feature: Registration

  Scenario: Successful registration with correct user data
    Given The user is on registration page
    When The user enters valid data
    Then User name is displayed on the page

  Scenario: Unsuccessful registration with existing user data
    Given The user is on registration page
    When The user enters already existing data
    Then Registration error message is displayed