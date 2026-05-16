Feature: login feature with scenario outline

  Scenario Outline:s8- login to application
    Given user is at signup page
    When user enters "<Name>" inside form
    And user enters age as <Age>
    And user confirm gender as "<Gender>"
    Then user gets created

    Examples:
      | Name | Age | Gender|
      | Amol | 10 | Male|
      | Sonali | 20 | Female|
      | Monika | 30 | Female|

    Scenario: s9-login to application
      Given user is at signup page
      When user enters "Mahesh" inside form
      And user enters age as 30
      And user confirm gender as "Male"
      Then user gets created