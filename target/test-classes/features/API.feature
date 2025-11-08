Feature: API Example

  Scenario: Create post via API
    Given user creates a post with title "foo" and body "bar"
    Then API returns status 201
