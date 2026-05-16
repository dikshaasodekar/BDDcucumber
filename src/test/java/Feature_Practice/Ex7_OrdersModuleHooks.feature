Feature: place order features
  Background:
    Given user should get logged in
    And user should be at orders page

    Scenario: s1-Fetch current placed order
      When user click on current orders
      Then user should see currently placed order

  Scenario: s2-Fetch previously placed order
    When user click on past orders
    Then user should see previously placed order

  Scenario: s3-Fetch canceled order info
    When user click on cancel orders
    Then user should see canceled order info
