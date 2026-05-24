Feature: Positive POST Register API Tests

  Scenario: Case-P01 User register
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response status code should be 200

  Scenario Outline:Case-P01 Users register
    When user sends register request with "<email>" and "<password>"
    Examples:
      | email              | password |
      | eve.holt@reqres.in | pistol   |

  @loginDataTable
  Scenario Outline:Case-P02 A successful users register request with Datatable.
    When user sends register request
      | email    | <email>    |
      | password | <password> |
    Examples:
      | email                  | password |
      | eve.holt@reqres.in     | pistol   |

  Scenario:Case-P03 The register response schema validation
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response register schema should be valid
    And the response status code should be 200

  Scenario: Case-P04 The register response model validation
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response register model should be valid
    And the response status code should be 200

  Scenario: Case-P05 Successfully register header validation
    Given user send register request with "eve.holt@reqres.in" and "pistol"
    Then the response register headers should be valid
    And the response status code should be 200