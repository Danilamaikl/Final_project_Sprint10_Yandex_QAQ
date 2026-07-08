@advert
Feature: Actions with adverts

  @makeAdvert
  Scenario: Successful advert making
    Given The user is authorized
    When The user makes advert
    Then Advert is displayed

  @renewAdvert
  Scenario: Successful advert changing
    Given The user is authorized
    And Advert is made
    When The user renews advert
    Then Advert is renewed

  @renewAdvert
  Scenario: Successful advert deletion
    Given The user is authorized
    And Advert is made
    When The user deletes advert
    Then There is no adverts on user profile page