Feature: Sample API Testing with Rest Assured and Cucumber

  Scenario: GET /api/hello returns Hello, World!
    Given the API is running
    When I send a GET request to "/api/hello"
    Then the response status should be 200
    And the response body should be "Hello, World!"

  Scenario: POST /api/echo echoes the message
    Given the API is running
    When I send a POST request to "/api/echo" with body:
      | message |
      | test    |
    Then the response status should be 200
    And the response JSON should have "message" with value "test"
