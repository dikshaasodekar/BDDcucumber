Feature: Login to application

  Scenario: s2-Login With Valid credentials
    Given open browser
    When user enters username
    And user enter password
    And user click on login button
    Then home page should be visible

    Scenario: s3-Login with invalid credentials
      Given open browser
      When user enters username
      And user enter Wrong password
      And user click on login button
      Then error msg should be visible
