Feature:Positive Get Users API Test

  Scenario:Case-P01 Successfully submits get users request
    Given a Get request is sent to the users endpoint
    Then the response status code should be 200

  Scenario:Case-P02 The response body schema validation
    Given a Get request is sent to the users endpoint
    When the response users schema should valid
    Then the response status code should be 200

  Scenario:Case-P03 The response headers validation
    Given a Get request is sent to the users endpoint
    When the response users headers should valid
    Then the response status code should be 200

  Scenario: Case-P04 User response model validation
    Given a Get request is sent to the users endpoint
    Then the user response model should be valid
    And the response status code should be 200

  Scenario: Case-P05 Successfully get users headers validation
    Given a Get request is sent to the users endpoint
    Then the response get users headers should be valid
    And the response status code should be 200