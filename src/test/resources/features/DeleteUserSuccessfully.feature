Feature: Successfully Delete User API Test

  Scenario: Case1: Successfully delete user validation
    Given a Delete request is sent to the user "2" endpoint
    Then the response status code should be 204

  Scenario: Case2: Successfully delete user headers validation
    Given a Delete request is sent to the user "2" endpoint
    Then the response status code should be 204
    And the response delete request should be valid

  Scenario:Case3: Successfully delete user detail validation
    Given a Delete request is sent to the user "2" endpoint
    Then the response status code should be 204
    And the response delete detail should be valid
