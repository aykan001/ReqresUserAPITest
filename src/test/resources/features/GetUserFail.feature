Feature: Fail Get User API Tests

  Scenario Outline: Case1: Invalid user requests
    Given a valid user id "<id>" is provided
    When a GET request is sent to the wrong user endpoint
    Then the response status code should be 404
    Examples:
      | id   |
      | 65656565 |
      | abc  |
      | @#$  |
      |      |
      | -1   |
      | 23   |

  Scenario: Case2: Sending requests with incorrect authorization
    Given a valid user id "2" is provided
    When  a GET request is sent to the wrong auth user endpoint
    Then the response status code should be 403


  Scenario: Case3: Submitting a request with incomplete authorization
    Given a valid user id "2" is provided
    When a GET request is sent to the missing auth user endpoint
    Then the response status code should be 401