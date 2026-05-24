Feature:Positive Update User API Test

  Scenario:Case-P01 Successfully update user validation
    Given user sends update request with "morpheus" and "zion resident"
    Then the response status code should be 200

  Scenario Outline:Case-P02 Successfully update users validation
    Given users send update request with "<name>" and "<job>"
    Then the response status code should be 200
    Examples:
      | name     | job           |
      | morpheus | zion resident |

  Scenario Outline: Case-P03 Successfully update users datatable validation
    When users send update request with name and job
      | <name> | name |
      | <job>  | job  |
    Then the response status code should be 200
    Examples:
      | name     | job           |
      | morpheus | zion resident |

  Scenario:Case-P04 Successfully response update schema user validation
    Given user sends update request with "morpheus" and "zion resident"
    Then the response update user schema should be valid
    And the response status code should be 200

  Scenario:Case-P05 Successfully response update user model validation
    Given user sends update request with "morpheus" and "zion resident"
    Then the response update user model should be valid
    And the response status code should be 200

  Scenario: Case-P06 Successfully response update user headers validation
    Given user sends update request with "morpheus" and "zion resident"
    Then the response update user headers should be valid
    And the response status code should be 200



