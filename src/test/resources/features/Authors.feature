Feature: Authors API

  # Happy Paths
  @Test @Authors @HappyPath
  Scenario: Get all authors
    When I Get all authors
    Then the response status should be 200
    And the response should contain a list of authors

  @Test @Authors @HappyPath
  Scenario: Create a new author with valid data
    When I add new author with body "new_author" from file "request-authors"
    Then the response status should be 200

  @Test @Authors @HappyPath
  Scenario: Get authors by book id
    When I get authors by book id 1
    Then the response status should be 200
    And the response should contain a list of authors

  @Test @Authors @HappyPath
  Scenario: Get an author by valid id
    When I get author with id 1
    Then the response status should be 200
    And the author first name should be "First Name 1"

  @Test @Authors @HappyPath
  Scenario: Update an existing author
    When I update author with id 1 with body "update_author" from file "request-authors"
    Then the response status should be 200

  @Test @Authors @HappyPath
  Scenario: Delete an author
    When I delete author with id 1
    Then the response status should be 200

  # Edge Cases
  @Test @Authors @EdgeCase
  Scenario: Get an author by non-existing id
    When I get author with id 99999
    Then the response status should be 404

  @Test @Authors @EdgeCase
  Scenario: Create an author with invalid value
    When I create author with invalid value with body "invalid_request_author" from file "request-authors"
    Then the response status should be 400

  @Test @Authors @EdgeCase
  Scenario: Update an author with invalid value
    When I update author with id 1 with invalid value with body "invalid_request_author" from file "request-authors"
    Then the response status should be 400