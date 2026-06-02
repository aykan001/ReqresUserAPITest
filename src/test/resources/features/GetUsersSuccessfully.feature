Feature:Positive Get Users API Test

  Scenario:Case1: Successfully submits get users request
    Given a Get request is sent to the users endpoint
    Then the response status code should be 200

  Scenario:Case2: The response body schema validation
    Given a Get request is sent to the users endpoint
    Then the response status code should be 200
    When the response users schema should valid


  Scenario: Case3: User response model validation
    Given a Get request is sent to the users endpoint
    And the response status code should be 200
    Then the users response model should be valid


  Scenario: Case4: Successfully get users headers validation
    Given a Get request is sent to the users endpoint
    And the response status code should be 200
    Then the response get users headers should be valid


  Scenario:Case5: Successfully get users detail validation
    Given a Get request is sent to the users endpoint
    And the response status code should be 200
    Then the response get users details should be valid
