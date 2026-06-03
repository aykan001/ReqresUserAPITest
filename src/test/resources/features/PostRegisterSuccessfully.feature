Feature: Successfully POST Register API Tests

  Scenario: Case1: User register
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200

  Scenario Outline:Case2: Users register
    When user sends register request with "<email>" and "<password>"
    Examples:
      | email              | password |
      | eve.holt@reqres.in | pistol   |

  @loginDataTable
  Scenario Outline:Case3: A successful users register request with Datatable.
    When user sends register request
      | email    | <email>    |
      | password | <password> |
    Examples:
      | email                  | password |
      | eve.holt@reqres.in     | pistol   |

  Scenario:Case4: The register response schema validation
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200
    And the response register schema should be valid

  Scenario: Case5: The register response model validation
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200
    And the response register model should be valid

  Scenario: Case6: Successfully register header validation
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200
    And the response register headers should be valid


  Scenario: Case7: Successfully response register detail validation
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200
    And the response register detail should be valid
