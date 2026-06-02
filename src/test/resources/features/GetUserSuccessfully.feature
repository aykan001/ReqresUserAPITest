Feature: Positive Get User API Tests

  Scenario Outline:Case-P01 Retrieve user with valid ID
    Given a valid user id "<id>" is provided
    When a GET request is sent to the user endpoint
    Then the response status code should be 200
    Examples:
      | id |
      | 1  |
      | 2  |
      | 3  |

  Scenario:Case-P02 Get user schema validation
    Given a valid user id "2" is provided
    When a GET request is sent to the user endpoint
    Then the response status code should be 200
    And the response user schema should be valid

  Scenario:Case-P03 Get user headers validation
    Given a valid user id "2" is provided
    When a GET request is sent to the user endpoint
    Then the response user headers should be valid
    Then the response status code should be 200

  Scenario: Case-P04 Get user model validation
    Given a valid user id "2" is provided
    When a GET request is sent to the user endpoint
    Then the user response model should be valid
    And  the response status code should be 200

  Scenario: CASE5: Verify user response by email with id
    Given a valid user id "2" is provided
    When a GET request is sent to the user endpoint
    And  the response status code should be 200
    Then verify user response due to user detail



