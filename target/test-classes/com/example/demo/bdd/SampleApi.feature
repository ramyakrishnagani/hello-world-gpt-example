Feature: Sample API Testing with Rest Assured and Cucumber

  Scenario: GET /api/hello returns Hello, World!
    Given the API is running
    When I send a GET request to "/api/hello"
    Then the response status should be 200
    And the response body should be "Hello, World!"

  Scenario: POST /api/echo echoes the message
    Given the API is running
    When I send a POST request to "/api/echo" with body:
      """
      {"message":"test"}
      """
    Then the response status should be 200
    And the response JSON should have "message" with value "test"

  Scenario: POST /api/echo with empty JSON returns empty object
    Given the API is running
    When I send a POST request to "/api/echo" with body:
      """
      {}
      """
    Then the response status should be 200
    And the response JSON should not have "message"

  Scenario: POST /api/echo with invalid JSON returns 400
    Given the API is running
    When I send a POST request to "/api/echo" with body:
      """
      {message:invalid}
      """
    Then the response status should be 400

  Scenario: GET unknown endpoint returns 404
    Given the API is running
    When I send a GET request to "/api/notfound"
    Then the response status should be 404

  Scenario: POST /api/echo with nested JSON is echoed back
    Given the API is running
    When I send a POST request to "/api/echo" with body:
      """
      {"user": {"id": 1, "name": "Alice"}}
      """
    Then the response status should be 200
    And the response JSON should have "user.name" with value "Alice"

  # Items API
  Scenario: Create an item and retrieve it
    Given the API is running
    When I send a POST request to "/api/items" with body:
      """
      {"name":"Item A","price":9.99}
      """
    Then the response status should be 201
    And I save the response JSON "id" as "itemId"
    When I send a GET request to "/api/items/{itemId}"
    Then the response status should be 200
    And the response JSON should have "name" with value "Item A"

  Scenario: Update an existing item
    Given the API is running
    When I send a POST request to "/api/items" with body:
      """
      {"name":"Item B","price":5.00}
      """
    Then the response status should be 201
    And I save the response JSON "id" as "itemId"
    When I send a PUT request to "/api/items/{itemId}" with body:
      """
      {"name":"Item B Updated","price":7.50}
      """
    Then the response status should be 200
    When I send a GET request to "/api/items/{itemId}"
    Then the response JSON should have "name" with value "Item B Updated"
