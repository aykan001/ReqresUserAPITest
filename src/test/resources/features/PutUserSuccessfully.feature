Feature:Successfully Update User API Test

  Scenario:Case1: Successfully update user validation
    Given user sends update request with "morpheus" and "zion resident"
    Then the response status code should be 200

  Scenario Outline:Case2: Successfully update users validation
    Given users send update request with "<name>" and "<job>"
    Then the response status code should be 200
    Examples:
      | name     | job           |
      | morpheus | zion resident |

  Scenario Outline: Case3: Successfully update users datatable validation
    When users send update request with name and job
      | <name> | name |
      | <job>  | job  |
    Then the response status code should be 200
    Examples:
      | name     | job           |
      | morpheus | zion resident |

  Scenario:Case4: Successfully response update schema user validation
    Given user sends update request with "morpheus" and "zion resident"
    Then the response status code should be 200
    And the response update user schema should be valid

  Scenario:Case5: Successfully response update user model validation
    Given user sends update request with "morpheus" and "zion resident"
    Then the response status code should be 200
    And the response update user model should be valid

  Scenario: Case6: Successfully response update user headers validation
    Given user sends update request with "morpheus" and "zion resident"
    Then the response status code should be 200
    And the response update user headers should be valid

  Scenario: Case7: Successfully response update detail validation
    Given user sends update request with "morpheus" and "zion resident"
    Then  the response status code should be 200
    And the response update user detail should be valid




