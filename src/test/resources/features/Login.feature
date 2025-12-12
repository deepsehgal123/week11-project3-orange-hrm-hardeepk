#noinspection CucumberPlusUndefinedStep
Feature: Login Feature
  In Order to perform successful login
  As a User


Scenario: Verify user should login successfully
When I enter username "Admin"
And I enter password "admin123"
And I click on the "Login" button
Then I should see the "Welcome" message

Scenario: Verify that the logo is displayed on homepage
Given I am logged into the application as an admin
Then the logo should be displayed

Scenario: Verify user should logout successfully
Given I am logged into the application as an admin
When I click on the user profile logo
And I logout from the application
Then I should see the text "Login Panel"

Scenario Outline: Verify error message with invalid credentials
When I enter username <username>
And I enter password <password>
And I click on the "Login" button
Then I should see error message <errorMessage>

Examples:
| username          | password   | errorMessage        |
|                   | test123@gmail.com | Required         |
| test123           |               | Required         |
| test123@gmail.com | test123       | Invalid credentials |