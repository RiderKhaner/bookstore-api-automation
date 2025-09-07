Feature: Books API

  # Happy Paths
  @Test @Books @HappyPath
  Scenario: Get all books
    When I get all books
    Then the response status should be 200
    And the response should contain a list of books

  @Test @Books @HappyPath
  Scenario: Add a new book with valid data
    When I add new book with body "new_book" from file "request-books"
    Then the response status should be 200

  @Test @Books @HappyPath
  Scenario: Get a book by valid id
    When I get book with id 1
    Then the response status should be 200
    And the book title should be "Book 1"

  @Test @Books @HappyPath
  Scenario: Update an existing book
    When I update book with id 1 with body "update_book" from file "request-books"
    Then the response status should be 200

  @Test @Books @HappyPath
  Scenario: Delete a book
    When I delete the book with id 1
    Then the response status should be 200

  # Edge Cases
  @Test @Books @EdgeCase
  Scenario: Get a book by non-existing id
    When I get book with id 99999
    Then the response status should be 404

  @Test @Books @EdgeCase
  Scenario: Add a book with invalid value
    When I create book with invalid value with body "invalid_request_book" from file "request-books"
    Then the response status should be 400

  @Test @Books @EdgeCase
  Scenario: Update a book with invalid value
    When I update book with id 1 with invalid value with body "invalid_request_book" from file "request-books"
    Then the response status should be 400