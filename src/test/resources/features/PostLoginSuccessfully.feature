Feature: Successfully POST Login API Tests

  Scenario: Case1: User login
    Given one user sends login request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200

  Scenario Outline:Case2: Users login
    When users send login request with "<email>" and "<password>"
    Examples:
      | email              | password |
      | eve.holt@reqres.in | pistol   |

  @loginDataTable
  Scenario Outline:Case3: A successful users login request with Datatable.
    When users send login request
      | email    | <email>    |
      | password | <password> |
    Examples:
      | email                  | password |
      | eve.holt@reqres.in     | pistol   |

  Scenario: Case4: The login response model validation
    Given one user sends login request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200
    And the response login model should be valid


  Scenario: Case5: Successfully login headers validation
    Given one user sends login request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200
    And the response login headers should be valid

  Scenario:Case7: Successfully response login detail validation
    Given one user sends login request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200
    And the response login detail should be valid

