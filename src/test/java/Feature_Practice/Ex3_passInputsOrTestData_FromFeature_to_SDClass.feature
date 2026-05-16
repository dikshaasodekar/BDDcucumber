Feature: login to app with test data

  Scenario: S4-Login with Valid data
    Given open browser
    When user enters username as "abc"
    And user enter password as "xyz"
    And user click on login button
    Then home page should be visible with "Swag Lab" logo text