Feature: Student Registration Form

  Scenario: Fill student registration form
    Given user opens student registration form page
    When user enters first name
    And user enters email
    And user selects gender
    And user enters mobile number
    And user enters date of birth
    And user enters subjects
    And user selects hobbies
    And user enters current address
    Then form should be filled successfully