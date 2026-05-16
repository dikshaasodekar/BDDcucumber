Feature: Login to application

Background:
    Given open browser
    When user enters username

  Scenario: s5-Login With Valid credentials
    And user enter password
    And user click on login button
    Then home page should be visible

    Scenario: s6-Login with invalid credentials
      And user enter Wrong password
      And user click on login button
      Then error msg should be visible
