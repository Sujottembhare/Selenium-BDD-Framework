Feature:Login Functionality

Scenario:To test the login functionality with valid credentials

Given user is on login page 
When user enters valid username and password
And user click on submit button
Then user should see the homepage

 Scenario Outline: To test login with multiple invalid credentials
    Given user is on login page
    When user enters invalid "<username>" and "<password>" credentials
    Then user should see an error message
    Examples:
      | username      | password     |
      | standard_user | wrong123     |
      | standard_user | abc123       |
      | invalid_user  | secret_sauce |
      | invalid_user  | wrong123     |
   