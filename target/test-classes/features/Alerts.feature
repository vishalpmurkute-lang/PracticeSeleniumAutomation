Feature: Alerts Demo

  Scenario: Handle simple alert
    Given user is on demoqa alerts page
    When user clicks the alert button
    Then the alert text should be displayed and accepted
