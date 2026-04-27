@new_customer_feature
Feature: New Customer feature

  @nc001
  Scenario: NC001 -  Name can not be empty
    #Given I open "chrome" browser and move to the Login page
    When Lily login to the application with user id "mngr659969" and password "ytYqEsa"
    When Lily navigate to the new customer page
    When I enter customer name as ""
    Then I should see an error message as "Customer name must not be blank"

  Scenario: NC002 - Name can not be numeric
    #Given I open "chrome" browser and move to the Login page
    When Lily login to the application with user id "mngr659969" and password "ytYqEsa"
    When I navigate to the new customer page
    When I enter customer name as "9999"
    Then I should see an error message as "Numbers are not allowed"


  Scenario: NC003 - Name can not have special characters
    #Given I open "chrome" browser and move to the Login page
    When I login to the application with user id "mngr656769" and password "EgUqEmY"
    When I navigate to the new customer page
    When I enter customer name as "@@"
    Then I should see an error message as "Special characters are not allowed"


  Scenario: NC004 - Name first character can not have space
    #Given I open "chrome" browser and move to the Login page
    When I login to the application with user id "mngr656769" and password "EgUqEmY"
    When I navigate to the new customer page
    When I enter customer name as " love"
    Then I should see an error message as "First character can not have space"

  Scenario Outline: Verify Customer name text box with Cucumber expression
    Given I login to the application with user id "<user_name>" and password "<password>"
    When I navigate to the new customer page
    When I enter customer name as "<customer_name>"
    Then I should see an error message as "<error_message>"
    Examples:
      | user_name  | password | customer_name | error_message                      |
      | mngr659969 | ytYqEsa  | {EMPTY}       | Customer name must not be blank    |
      | mngr659969 | ytYqEsa  | 123name       | Numbers are not allowed            |
      | mngr659969 | ytYqEsa  | name!@#ha     | Special characters are not allowed |
      | mngr659969 | ytYqEsa  | {SPACE}name   | First character can not have space |

