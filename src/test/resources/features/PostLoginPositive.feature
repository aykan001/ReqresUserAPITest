Feature: Positive POST Login API Tests

  Scenario: Case-P01 User login
    Given one user sends login request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200

  Scenario Outline:Case-P01 Users login
    When users send login request with "<email>" and "<password>"
    Examples:
      | email              | password |
      | eve.holt@reqres.in | pistol   |

  @loginDataTable
  Scenario Outline:Case-P02 A successful users login request with Datatable.
    When users send login request
      | email    | <email>    |
      | password | <password> |
    Examples:
      | email                  | password |
      | eve.holt@reqres.in     | pistol   |

  Scenario: Case-P04 The login response model validation
    Given one user sends login request with "eve.holt@reqres.in" and "pistol"
    Then the response login model should be valid
    And the response status code should be 200

  Scenario: Case-P05 Successfully login headers validation
    Given one user sends login request with "eve.holt@reqres.in" and "pistol"
    Then the response login headers should be valid
    And the response status code should be 200
