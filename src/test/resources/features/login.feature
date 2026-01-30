Feature: Login

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user enters username "Admin" and password "admin123"
    Then the login is successful