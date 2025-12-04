Feature: Login functionality
@smoke
  Scenario: Valid admin login
    Given user navigate to JTB application
    When when user enter admin email and password
    And user clicks on login
    Then user is successfully logged in

@smoke2
  Scenario Outline: Validating invalid user login
    Then the user enters email and password and clicks on login then sees the error message
    Examples:
      | email | password | errorMessage |
      |multititech11@gmail.com |passsss11   |Invalid credentials|
      |admxyz@gmail.com  |Mtech@8118#   |Invalid credentials|
      |    |Mtech@8118#  |provide a valid email|
      |multititech11@gmail.com |    | Password is required |