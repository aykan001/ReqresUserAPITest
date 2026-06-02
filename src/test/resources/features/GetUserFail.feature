Feature: Negative Get User API Tests

  Scenario Outline: Case-N01 Invalid user requests should return 404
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