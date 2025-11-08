Feature: Login DemoQA Form (sample)

  Scenario: Fill simple form
    Given user is on the demoqa text box page
    When user fills the form with "Vishal" and "vishal@example.com" and "Some Address"
    Then form should be submitted successfully
