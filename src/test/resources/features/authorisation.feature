@authorisation
Feature: Authorization

  Scenario: Successful authorization with correct user data
    Given The user is on login page
    When The user enters correct data
    Then User name is displayed