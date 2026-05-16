Feature: login to app
  Scenario: login eith Valid Credentials
    Given  user is at login page
    When user enters username
    And user enter password
    And user click on login button
    Then home page should be visible
