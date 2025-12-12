#noinspection CucumberPlusUndefinedStep
Feature: OrangeHRM Users and Login Management
  As an admin user
  I want to manage users and login functionality
  So that system users can be added, searched, deleted and login can be verified

  # ===================== UsersTest Scenarios =====================

  Scenario: Admin should add user successfully
    Given I am logged into the application as an admin
    When I click on the "Admin" tab
    Then I should see the text "System Users"
    When I click on the "Add" button
    Then I should see the text "Add User"
    When I select user role "Admin"
    And I enter employee name "Ananya Dash"
    And I enter username
    And I select status "Disable"
    And I enter password
    And I enter confirm password
    And I click on the "Save" button
    Then I should see the message "Successfully Saved"

  Scenario: Search the user created and verify it
    Given I am logged into the application as an admin
    When I click on the "Admin" tab
    Then I should see the text "System Users"
    When I enter username
    And I select user role "Admin"
    And I select status "Disable"
    And I click on the "Search" button
    Then the user should be displayed in the result list

  Scenario: Verify that admin should delete the user successfully
    Given I am logged into the application as an admin
    When I click on the "Admin" tab
    Then I should see the text "System Users"
    When I enter username
    And I select user role "Admin"
    And I select status "Disable"
    And I click on the "Search" button
    Then the user should be displayed in the result list
    When I select the user checkbox
    And I click on the "Delete" button
    And I confirm deletion
    Then I should see the message "Successfully Deleted"

  Scenario Outline: Search the user and verify record found
    Given I am logged into the application as an admin
    When I click on the "Admin" tab
    Then I should see the text "System Users"
    When I enter username <username>
    And I select user role <userRole>
    And I enter employee name <employeeName>
    And I select status <status>
    And I click on the "Search" button
    Then I should see the message "(1) Record Found"
    And I should see username <username>
    When I click on the "Reset" tab

    Examples:
      | username      | userRole | employeeName   | status  |
      | Admin         | Admin    | Paul Collings  | Enable  |
      | Cassidy.Hope  | ESS      | Cassidy Hope   | Enable  |
      | Nina.Patel    | ESS      | Nina Patel     | Enable  |
      | Odis.Adalwin  | Admin    | Odis Adalwin   | Enable  |

  # ===================== LoginTest Scenarios =====================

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
